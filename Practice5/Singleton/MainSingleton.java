package Practice5.Singleton;

public class MainSingleton {
    public static void main(String[] args) {

        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.setLevel(LogLevel.INFO);

        logger1.log("First message", LogLevel.INFO);
        logger2.log("Second message", LogLevel.ERROR);

        System.out.println(logger1 == logger2);
    }
}
