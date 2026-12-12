package prop.commands;

import java.util.Properties;

import prop.PropService;

public class RemoveCommand implements Command{

    private String[] source;
    private String key;

    public RemoveCommand(String[] source){
        this.source = source;
    }

    @Override
    public void execute() {
        if(!source[0].equals("rm")) PropService.printErrorAndExit("prop : " + source[0] + " != rm");;

        if(source.length < 2) PropService.printErrorAndExit("prop : try prop help");

        if(source.length > 2) PropService.printErrorAndExit("prop : tey prop help");

        if(source.length == 2){

            this.key = source[1];

            Properties prop = PropService.loadProp();
            
            if(prop == null) PropService.printErrorAndExit("prop error : properties is null");

            Object obj = prop.remove(key);

            boolean save = PropService.saveProp(prop);

            if(obj != null && save){
                PropService.printAndExit("prop : " + key + " Removed");
            }else{
                PropService.printAndExit("prop : Error remove " + key);
            }
        }
    }
    
}
