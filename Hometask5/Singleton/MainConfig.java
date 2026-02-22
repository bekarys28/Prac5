package Hometask5.Singleton;

public class MainConfig {
    public static void main(String[] args) {

        ConfigurationManager c1 =
                ConfigurationManager.getInstance();

        ConfigurationManager c2 =
                ConfigurationManager.getInstance();

        c1.set("mode","test");

        System.out.println(c2.get("mode"));
        System.out.println(c1 == c2);
    }
}