package Practice5.Prototype;

public class Armor implements Cloneable{
    int defense;

    Armor(int d){ defense=d; }

    public Armor clone(){
        return new Armor(defense);
    }
}
