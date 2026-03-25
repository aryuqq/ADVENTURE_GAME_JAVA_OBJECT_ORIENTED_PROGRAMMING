package CLASE;

import java.util.ArrayList;
import java.util.Random;

public class Enemy extends Entity{
    Random rand;
    int damage;
    ArrayList<Spell> abilities;
    Ice ability1;
    int damage1 , damage2 , damage3;
    int manacost1 ,manacost2 ,manacost3 ;
    Fire ability2;
    Earth ability3;

    public Enemy(){
        super(70 , 100 , 70 , 100);
        rand = new Random();
        this.isImmuneFire = rand.nextBoolean();
        this.isImmuneEarth = rand.nextBoolean();
        this.isImmuneIce = rand.nextBoolean();
        damage = rand.nextInt(20 , 30);
        abilities = new ArrayList<>();
        damage1 = rand.nextInt(10 , 25);
        damage2 = rand.nextInt(10 , 25);
        damage3 = rand.nextInt(10 , 25);
        manacost1 = rand.nextInt(30 , 50);
        manacost2 = rand.nextInt(30 , 50);
        manacost3 = rand.nextInt(30 , 50);
        ability1 = new Ice(damage1 , manacost1);
        ability2 = new Fire(damage2 , manacost2);
        ability3 = new Earth(damage3 , manacost3);
        abilities.add(ability1);
        abilities.add(ability2);
        abilities.add(ability3);
        ability_list.addAll(abilities);
    }

    @Override
    public void reciveDamage(int damage) {
        if(rand.nextBoolean()){
            System.out.println("Your enemy recived half of the damage");
            damage = damage/2;
        }

        this.current_health = this.current_health - damage;
    }

    @Override
    public int getDamage() {
        if(rand.nextBoolean()){
            System.out.println("Your enemy dobled the damage");
            return this.damage * 2;
        }

        return this.damage;
    }

    public String toString(){
       return "Health: " + this.current_health + " Damage: " + this.damage + " Mana: " + this.current_mana;
    }

}
