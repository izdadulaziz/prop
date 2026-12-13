package prop.commands;

import prop.PropService;

public class ListCommand implements Command{

    private String[] source;
    private String subcommand;

    public ListCommand(String[] source){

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
        if(!this.source[0].equals("list")) PropService.printErrorAndExit("prop error : " + this.source[0] +" != list");


        if(this.subcommand == null){
            PropService.printAndExit("LIST : \n" + PropService.printPropKeys());
        }else{
            PropService.printAndExit("LIST : \n" + PropService.printPropKeysSystem());
        }

    }
    
}
