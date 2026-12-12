package prop.commands;

import prop.PropConfig;

public class VersionCommand implements Command{

    @Override
    public void execute(){
        System.out.println("prop : " + PropConfig.VERSION);
    }
}