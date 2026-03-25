package CLASE;

import java.util.Random;

public class Rogue extends Character{
    Random rand;
    Ice ability1;
    Fire ability2;
    Earth ability3;
    int damage1 , damage2 , damage3 , manacost1 , manacost2 , manacost3;

    public Rogue(String cname , int experience , int lvl){
        super(cname , experience , lvl);
        rand = new Random();
        this.isImmuneFire = false;
        this.isImmuneEarth = true;
        this.isImmuneIce = false;
        this.current_health = 100;
        this.current_mana = 100;
        this.max_mana = 100;
        this.max_health = 100;
        this.description = "ROGUE";
        damage1 = rand.nextInt(30 , 60);
        damage2 = rand.nextInt(10 , 25);
        damage3 = rand.nextInt(10 , 25);
        manacost1 = rand.nextInt(20 , 30);
        manacost2 = rand.nextInt(30 , 50);
        manacost3 = rand.nextInt(30 , 50);
        ability1 = new Ice(damage2 , manacost2);
        ability2 = new Fire(damage1 , manacost1);
        ability3 = new Earth(damage3 , manacost3);
        ability_list.add(ability1);
        ability_list.add(ability2);
        ability_list.add(ability3);
    }


    @Override
    public void calculateAttributes() {
        this.strength = this.level * 2;
        this.dexterity = this.level * 2;
        this.charisma = this.level * 5;
    }


    @Override
    public int calculateDamage() {
        return this.charisma * 5;
    }

    @Override
    public void reciveDamage(int damage) {
        if(rand.nextBoolean()){
            System.out.println("You are lucky.You recived half of the damage");
            damage = damage/2;
        }
        this.setCurrent_Health(this.getCurrent_health() - damage);
    }

    @Override
    public int getDamage() {
        if(rand.nextBoolean()){
            System.out.println("You are lucky.You doubled your attack damage");
            return this.calculateDamage() * 2;
        }

        return this.calculateDamage();
    }



}
