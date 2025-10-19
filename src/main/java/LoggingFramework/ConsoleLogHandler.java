package LoggingFramework;

public class ConsoleLogHandler implements LogHandler{

    @Override
    public void log(LogMessage logMessage) {
        System.out.println(logMessage.formatter());
    }
}
