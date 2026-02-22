package Practice5.Singleton;

import java.io.FileWriter;
import java.io.IOException;

public class Logger {
    private static volatile Logger instance;
    private LogLevel level = LogLevel.INFO;

    private Logger(){}

    public static Logger getInstance() {
        if(instance == null){
            synchronized (Logger.class){
                if(instance == null){
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    public void setLevel(LogLevel level){
        this.level = level;
    }

    public synchronized void log(String msg, LogLevel msgLevel){
        if(msgLevel.ordinal() >= level.ordinal()){
            try(FileWriter fw = new FileWriter("log.txt", true)){
                fw.write(msgLevel + ": " + msg + "\n");
            }catch(IOException e){}
        }
    }
}