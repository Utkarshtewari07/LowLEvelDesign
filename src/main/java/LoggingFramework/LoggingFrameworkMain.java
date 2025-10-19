package LoggingFramework;

public class LoggingFrameworkMain {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        LogConfig config = new LogConfig(LogLevel.INFO);
        config.addHandler(new ConsoleLogHandler());

        Logger logger = Logger.getInstance(config);

        logger.info("Printing info logs");
        logger.debug("Printing debug logs");


    }
}
