package Practice5.Prototype;

public class Skill implements Cloneable{
    String name;

    Skill(String n){ name=n; }

    public Skill clone(){
        return new Skill(name);
    }
}
