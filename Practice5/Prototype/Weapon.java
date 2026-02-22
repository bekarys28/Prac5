package Practice5.Prototype;

public class Weapon implements Cloneable{
    int damage;

    Weapon(int d){ damage=d; }

    public Weapon clone(){
        return new Weapon(damage);
    }
}