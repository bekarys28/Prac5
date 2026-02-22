package Practice5.Singleton;

import java.io.BufferedReader;
import java.io.FileReader;

public class LogReader {
    public static void read(LogLevel level) throws Exception{
        BufferedReader br = new BufferedReader(new FileReader("log.txt"));
        String line;
        while((line = br.readLine()) != null){
            if(line.startsWith(level.toString()))
                System.out.println(line);
        }
        br.close();
    }
}