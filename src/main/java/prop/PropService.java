package prop;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import prop.commands.Command;
import prop.commands.GetCommand;
import prop.commands.HelpCommand;
import prop.commands.RemoveCommand;
import prop.commands.SetCommand;
import prop.commands.VersionCommand;


public class PropService {

    public static void printErrorAndExit(String message){
        System.err.println(message);
        System.exit(1);
    }

    public static void printAndExit(String message){
        System.out.println(message);
        System.exit(0);
    }


    public static Path getPropPath(){
        String home = System.getenv("HOME");
        return Path.of(home + PropConfig.DIR_CONFIG + PropConfig.FILE_CONFIG);
    }

    public static Properties loadProperties(Path path){
        
        try{
            Properties prop = new Properties();
            Path dir = path.getParent();

            if(dir != null && Files.notExists(dir)){
                Files.createDirectories(dir);
               
            }
            if(Files.notExists(path)){
                Files.createFile(path);
            }

            try(InputStream in = Files.newInputStream(path)){
                prop.load(in);
            }

            return prop;

        }catch(Exception e){
            e.printStackTrace();
            return  null;
        }
    }

    public static boolean saveProperties(Path path, Properties prop){
         try{
            Path dir = path.getParent();

            if(dir != null && Files.notExists(dir)){
                Files.createDirectories(dir);
              
            }

            if(Files.notExists(path)){
                Files.createFile(path);
            }

            try(OutputStream out = Files.newOutputStream(path)){
                prop.store(out, null);
            }

            return true;

        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }


    public static Properties loadProp(){
        return PropService.loadProperties(PropService.getPropPath());
    }

    public static boolean saveProp(Properties prop){
        return PropService.saveProperties(PropService.getPropPath(), prop);
    }

    public static Command parse(String[] args){
        if(args.length >= 1){
            switch(args[0].trim().toLowerCase()){
                case "get":
                    return new GetCommand(args);
                case "set":
                    return new SetCommand(args);
                case "rm":
                    return new RemoveCommand(args);
                case "version":
                    return new VersionCommand();
                case "help":
                    return new HelpCommand();
                default:
                    return new HelpCommand();
            }
        }else{
            return new HelpCommand();
        }
    }


    
}
