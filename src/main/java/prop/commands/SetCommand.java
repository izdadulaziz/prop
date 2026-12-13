package prop.commands;

import java.util.Properties;

import prop.PropService;

public class SetCommand implements Command{

    private String[] source;
    private String key;
    private String value;
    private String subcommand;


    public SetCommand(String[] source){
        this.source = source;

        if(this.source.length == 3 || this.source.length == 4){
            if(this.source.length == 3){
                this.key = source[1];
                this.value = source[2];
            }else if (this.source.length == 4){
                if(source[1].equals("system")){
                    this.key = source[2];
                    this.value = source[3];
                    this.subcommand = source[1];
                }else{
                    PropService.printErrorAndExit("prop error : subcommand " + source[1] + "?");
                }
            }
        }
    }

    @Override
    public void execute() {
        if(!source[0].equals("set")) PropService.printErrorAndExit("prop : " + source[0] + " != set");

        Properties prop = null;

        if(subcommand == null){
            prop = PropService.loadProp();
        }else{ 
            if(!subcommand.equals("system")) PropService.printErrorAndExit("prop error : subcommand " + this.subcommand + "?");
            prop = PropService.loadPropSystem();
        }

        if(prop == null) PropService.printErrorAndExit("prop error : properties is null");
        if(this.key == null || this.value == null) PropService.printErrorAndExit("prop error : key and value null");

        prop.setProperty(key, value);

        boolean result = false;

        if(subcommand == null){
            result = PropService.saveProp(prop);
        }else{
            result = PropService.savePropSystem(prop);
        }

        if(result == false) PropService.printErrorAndExit("prop error : error save");

    }


    
}
