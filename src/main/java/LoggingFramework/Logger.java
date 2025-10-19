package LoggingFramework;

public class Logger {

    // Make a map of < level , value >


    private static Logger loggerInstance;
    private LogConfig config;

    private Logger(LogConfig config){
        this.config = config;
    }

    public static Logger getInstance(LogConfig config){
        if(loggerInstance == null){
            loggerInstance = new Logger(config);
        }
        return loggerInstance;
    }

    public void log(LogLevel level, String message){
        LogMessage logMessage = new LogMessage(level, message);

        for (LogHandler handler : config.getHandler()){
            handler.log(logMessage);
        }
    }

    public void debug(String message){
        log(LogLevel.DEBUG,message);
    }

    public void info(String message){
        log(LogLevel.INFO,message);
    }
}
