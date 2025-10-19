package LoggingFramework;


import java.util.ArrayList;
import java.util.List;


/**
 * This file contains the Logger configurations
 */
public class LogConfig {

    private LogLevel level;
    private List<LogHandler> handler;

    public LogConfig(LogLevel level){
        this.level = level;
        this.handler = new ArrayList<>();
    }

    public void addHandler(LogHandler logHandler){
        handler.add(logHandler);

    }

    public List<LogHandler> getHandler(){
        return this.handler;
    }
}
