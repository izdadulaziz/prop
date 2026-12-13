package prop;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.AccessDeniedException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.Properties;
import java.util.Set;

import prop.commands.ClearCommand;
import prop.commands.Command;
import prop.commands.GetCommand;
import prop.commands.HelpCommand;
import prop.commands.ListCommand;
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

    public static Path getPropSystemPath(){
        return Path.of(PropConfig.DIR_CONFIG_SYSTEM + PropConfig.FILE_CONFIG_SYSTEM);
    }

    public static void setPermission(Path path, String prem){
        try {
            if(FileSystems.getDefault().supportedFileAttributeViews().contains("posix")){
                Set<PosixFilePermission> permissions = PosixFilePermissions.fromString(prem);
                Files.setPosixFilePermissions(path, permissions);
            }
        } catch (Exception e) {
            // nothing
        }
    }

    public static Properties loadPropertiesSystem(Path path){
        Properties prop = new Properties();

        try{

            Path dir = path.getParent();

            if(dir != null && Files.notExists(dir)){
                Files.createDirectories(dir);
                setPermission(dir, "rwxr-xr-x");
            }

            if(Files.notExists(path)){
                Files.createFile(path);
                setPermission(path, "rw-rw-rw");
            }

            try (InputStream in = Files.newInputStream(path)) {
                prop.load(in);   
            }

            return prop;

        }catch(AccessDeniedException e){
            PropService.printErrorAndExit("prop : permission denied! Use sudo or user root");
        }catch(Exception e){
            return null;
        }

        return null;
    }

    public static boolean savePropertiesSystem(Properties prop, Path path){

        try{

            Path dir = path.getParent();

            if(dir != null && Files.notExists(dir)){
                Files.createDirectories(dir);
                setPermission(dir, "rwxr-xr-x");
            }

            if(Files.notExists(path)){
                Files.createFile(path);
                setPermission(path, "rw-rw-rw");
            }

            try (OutputStream out = Files.newOutputStream(path)) {
                prop.store(out, null);
            }

            return true;

        }catch(AccessDeniedException e){
            PropService.printErrorAndExit("prop : permission denied! Use sudo or user root");
        }catch(Exception e){
            return false;
        }

        return false;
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

    public static Properties loadPropSystem(){
        return PropService.loadPropertiesSystem(PropService.getPropSystemPath());
    }

    public static boolean savePropSystem(Properties prop){
        return PropService.savePropertiesSystem(prop, PropService.getPropSystemPath());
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
                case "list":
                    return new ListCommand(args);
                case "clear":
                    return new ClearCommand(args);
                default:
                    return new HelpCommand();
            }
        }else{
            return new HelpCommand();
        }
    }

    public static String printPropKeys(){
        Properties prop = PropService.loadProp();
        if(prop == null) return null;

        Set<String> keys =  prop.stringPropertyNames();

        StringBuilder sb = new StringBuilder();

        for(String key : keys){
            sb.append(key +"\n");
        }

        return sb.toString();
    }

      public static String printPropKeysSystem(){
        Properties prop = PropService.loadPropSystem();
        if(prop == null) return null;

        Set<String> keys =  prop.stringPropertyNames();

        StringBuilder sb = new StringBuilder();

        for(String key : keys){
            sb.append(key +"\n");
        }

        return sb.toString();
    }

    public static boolean clearProp(){
        Properties prop = PropService.loadProp();

        if(prop == null) return false;

        prop.clear();

        boolean save = PropService.saveProp(prop);

        return save;
    }

     public static boolean clearPropSystem(){
        Properties prop = PropService.loadPropSystem();

        if(prop == null) return false;

        prop.clear();

        boolean save = PropService.savePropSystem(prop);

        return save;
    }

    
}
