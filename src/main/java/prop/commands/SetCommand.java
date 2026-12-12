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
    }

    @Override
    public void execute() {
        if(!source[0].equals("set")) PropService.printErrorAndExit("prop : " + source[0] + " != set");

        if(source.length < 3) PropService.printErrorAndExit("prop : try prop help");

        if(source.length > 4) PropService.printErrorAndExit("prop : try prop help");

        if(source.length >= 3){
            this.key = source[1];
            this.value = source[2];

            if(source.length == 4){
                this.subcommand = source[3];
            }
        }

        Properties prop = PropService.loadProp();

        if(prop == null) PropService.printErrorAndExit("prop error : properties is null");

        if(subcommand != null){
            if(subcommand.equals("-e")){
                // this.value = encrypt();
            }
        }

        prop.setProperty(key, value);

        boolean result = PropService.saveProp(prop);

        if(result == false) PropService.printErrorAndExit("prop : error save");

    }


    
}
