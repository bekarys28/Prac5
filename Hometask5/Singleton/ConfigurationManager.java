package Hometask5.Singleton;

import java.util.HashMap;
import java.util.Map;

public class ConfigurationManager {
    private static ConfigurationManager instance;
    private Map<String,String> settings = new HashMap<>();

    private ConfigurationManager(){}

    public static synchronized ConfigurationManager getInstance(){
        if(instance==null)
            instance=new ConfigurationManager();
        return instance;
    }

    public void set(String k,String v){
        settings.put(k,v);
    }

    public String get(String k){
        return settings.get(k);
    }
}