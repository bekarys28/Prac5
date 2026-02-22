package Practice5.Prototype;

public class MainPrototype {
    public static void main(String[] args) {

        Character character1 = new Character();
        character1.health = 100;
        character1.weapon = new Weapon(40);
        character1.armor = new Armor(25);
        character1.skills.add(new Skill("Fireball"));

        Character character2 = character1.clone();

        System.out.println(character1.health);
        System.out.println(character2.health);
    }
}
