package practic;

import java.util.*;

class Weapon implements Cloneable{
    String name;
    int damage;

    public Weapon(String n,int d){
        name=n;
        damage=d;
    }

    public Weapon clone(){
        return new Weapon(name,damage);
    }
}

class Armor implements Cloneable{
    String name;
    int defense;

    public Armor(String n,int d){
        name=n;
        defense=d;
    }

    public Armor clone(){
        return new Armor(name,defense);
    }
}

class Skill implements Cloneable{
    String name;

    public Skill(String n){ name=n; }

    public Skill clone(){
        return new Skill(name);
    }
}

class Character implements Cloneable{

    int hp,str,agi,intel;
    Weapon weapon;
    Armor armor;
    List<Skill> skills = new ArrayList<>();

    public Character clone(){
        Character c = new Character();
        c.hp=hp;
        c.str=str;
        c.agi=agi;
        c.intel=intel;

        c.weapon=weapon.clone();
        c.armor=armor.clone();

        for(Skill s:skills)
            c.skills.add(s.clone());

        return c;
    }

    public void show(){
        System.out.println("HP:"+hp+" STR:"+str+" AGI:"+agi+" INT:"+intel);
        System.out.println("Weapon:"+weapon.name);
        System.out.println("Armor:"+armor.name);
        for(Skill s:skills)
            System.out.println("Skill:"+s.name);
    }
}

public class prototype {
    public static void main(String[] args) {

        Character warrior = new Character();
        warrior.hp=100;
        warrior.str=20;
        warrior.agi=10;
        warrior.intel=5;
        warrior.weapon=new Weapon("Staff of Fire",40);
        warrior.armor=new Armor("Dragon Armor",60);
        warrior.skills.add(new Skill("Fireball"));

        Character clone = warrior.clone();
        clone.weapon.name="Potion bottles";
        clone.skills.add(new Skill("Hiller"));

        warrior.show();
        clone.show();
    }
}
