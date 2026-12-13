package prop.commands;

import java.util.Properties;

import prop.PropService;

public class GetCommand implements Command{

    private String[] source;
    private String key;
    private String subcommand;

    public GetCommand(String[] source){
        this.source = source;

        if(source.length == 2){
            this.key = source[1];
            this.subcommand = null;
        }else if (source.length == 3){
            if(source[1].equals("system")){
                this.key = source[2];
                this.subcommand = source[1];
            }else{
                PropService.printErrorAndExit("prop error : subcommand " + source[1] + "?");
            }
        }
    }

    @Override
    public void execute(){
        if(!source[0].equals("get")) PropService.printErrorAndExit("prop : " + source[0] + " != get");

        if(source.length == 2 || source.length == 3){

            Properties prop = null;

            if(subcommand == null){
                prop = PropService.loadProp();
            }else{
                if(!subcommand.equals("system")) PropService.printErrorAndExit("prop error : subcommand " + this.subcommand + "?");
                prop = PropService.loadPropSystem();
            }
            
            if(prop == null) PropService.printErrorAndExit("prop error : properties is null");
            if(this.key == null) PropService.printErrorAndExit("prop error : key is null");

            String value = prop.getProperty(key);

            if(System.console() == null){
                System.out.print(value);
            }else{
                if(value == null) value = "?";
                PropService.printAndExit("key : " + key + "\nvalue : " + value );
            }

        }else{
            PropService.printAndExit("prop : try prop help");
        }
    }
    
}
