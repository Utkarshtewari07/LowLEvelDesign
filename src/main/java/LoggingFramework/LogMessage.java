package LoggingFramework;

import java.util.Date;

public class LogMessage {
    private Date date;
    private String message;
    private LogLevel level;

    public LogMessage(LogLevel level, String message) {
        this.level = level;
        this.message = message;
        this.date = new Date();
    }

    public String formatter(){
        System.out.println("Inside Message Formatter");
        StringBuilder result = new StringBuilder();
        result.append("Timestamp").append(date).append("Log Level").append(level).append("Message").append(message);
        return result.toString();
    }




}
