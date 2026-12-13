package prop.commands;

import java.util.Properties;

import prop.PropService;

public class RemoveCommand implements Command{

    private String[] source;
    private String key;
    private String subcommand;

    public RemoveCommand(String[] source){
        this.source = source;
    }

    @Override
    public void execute() {
        if(!source[0].equals("rm")) PropService.printErrorAndExit("prop : " + source[0] + " != rm");;

        if(source.length == 2 || source.length == 3){

            if(source.length == 2){
                this.key = source[1];
                this.subcommand = null;
            }else if(source.length == 3){
                this.key = source[2];
                this.subcommand = source[1];
            }

            Properties prop = null;

            if(subcommand == null){
                prop = PropService.loadProp();
            }else{
                if(!subcommand.equals("system")) PropService.printErrorAndExit("prop error : " + this.subcommand + "?");
                prop = PropService.loadPropSystem();
            }
            
            if(prop == null) PropService.printErrorAndExit("prop error : properties is null");

            Object obj = prop.remove(key);

            boolean save = false;

            if(subcommand == null){
                save = PropService.saveProp(prop);
            }else{
                save = PropService.savePropSystem(prop);
            }

            if(obj != null && save){
                PropService.printAndExit("prop : " + key + " removed");
            }else{
                PropService.printAndExit("prop : Error remove " + key);
            }

        }else{
            PropService.printErrorAndExit("prop : try prop help");
        }
    }
    
}
