package LoggingSystem;

public class ErrorLogger extends Logger {

    public ErrorLogger(){
        super(LogLevel.ERROR);
    }

    @Override
    public void write(String message){
        System.out.println("Error " + message);
    }
}
