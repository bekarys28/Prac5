package Practice5.Prototype;

import java.util.ArrayList;
import java.util.List;

public class Character implements Cloneable{
    int health;
    Weapon weapon;
    Armor armor;
    List<Skill> skills = new ArrayList<>();

    public Character clone(){
        Character c = new Character();
        c.health = health;
        c.weapon = weapon.clone();
        c.armor = armor.clone();
        for(Skill s:skills)
            c.skills.add(s.clone());
        return c;
    }
}
