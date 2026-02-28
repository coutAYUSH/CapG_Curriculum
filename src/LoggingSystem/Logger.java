package LoggingSystem;

abstract class Logger {

    protected int level;
    protected Logger nextLogger;

    public Logger(int level){
        this.level = level;
    }

    protected abstract void write(String message);

    public void setNextLogger(Logger nextLogger){
        this.nextLogger = nextLogger;
    }

    public void logMessage(int level, String message){

        if(this.level <= level){
            write(message);
            return;
        }

        if(nextLogger != null){
            nextLogger.logMessage(level,message);
        }
    }
}
