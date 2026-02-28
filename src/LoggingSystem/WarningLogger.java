package LoggingSystem;

public class WarningLogger extends Logger {

    public WarningLogger(){
        super(LogLevel.WARNING);
    }

    @Override
    public void write(String message){
        System.out.println("WARNING " + message);
    }


}


