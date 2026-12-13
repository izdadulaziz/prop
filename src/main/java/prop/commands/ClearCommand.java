package prop.commands;

import prop.PropService;

public class ClearCommand implements Command{

    private String[] source;
    private String subcommand;

    public ClearCommand(String[] source){

        this.source = source;


        if(source.length == 1 || source.length == 2){
            if (source.length == 1){
                this.subcommand = null;
            }else{
                if(source[1].equals("system")){
                    this.subcommand = source[1];
                }else{
                    PropService.printErrorAndExit("prop error : subcommand " + source[1] + "?");
                }
            }
        }
    }

    @Override
    public void execute(){
        if(!this.source[0].equals("clear")) PropService.printErrorAndExit("prop error : " + this.source[0] +" != clear");


        if(this.subcommand == null){
            boolean clear = PropService.clearProp();

            if(clear){
                PropService.printAndExit("prop : clear all properties");
            }else{
                PropService.printErrorAndExit("prop error : error clear all properties");
            }
        }else{
            boolean clear = PropService.clearPropSystem();

            if(clear){
                PropService.printAndExit("prop : clear all system properties");
            }else{
                PropService.printErrorAndExit("prop error : error clear all system properties");
            }
        }

    }
    
}
