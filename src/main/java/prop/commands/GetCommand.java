package prop.commands;

import java.util.Properties;

import prop.PropService;

public class GetCommand implements Command{

    private String[] source;
    private String key;

    public GetCommand(String[] source){
        this.source = source;
    }

    @Override
    public void execute(){
        if(!source[0].equals("get")) PropService.printErrorAndExit("prop : " + source[0] + " != get");

        if(source.length < 2) PropService.printErrorAndExit("prop : try prop help");

        if(source.length > 2) PropService.printErrorAndExit("prop : try prop help");

        if(source.length == 2){

            this.key = source[1];

            Properties prop = PropService.loadProp();
            
            if(prop == null) PropService.printErrorAndExit("prop error : properties is null");

            String value = prop.getProperty(key);

            if(System.console() == null){
                System.out.print(value);
            }else{
                PropService.printAndExit(key + " : " + value);
            }

        }
    }
    
}
