package prop.commands;


public class HelpCommand implements Command{

    @Override
    public void execute(){
        System.out.println("USAGE : prop <command> <args> or prop <command> <subcommand> <args>\nCOMMAND:\n\thelp -> print this\n\tversion -> print version\n\tset [key] [value] -> set key and value\n\tget [key] -> return value of key\n\trm [key] -> remove a key\n\tclear -> clear all properties\n\tlist -> print all key\nSUBCOMMAND:\n\tsystem -> set key to properties system");
    }
    
}
