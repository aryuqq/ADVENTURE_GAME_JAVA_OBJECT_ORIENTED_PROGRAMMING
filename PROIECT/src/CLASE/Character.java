package CLASE;

import java.util.ArrayList;

abstract class Character extends Entity {
    public String characterName;
    public int xp;
    public int level;
    public String description;
    public int strength;
    public int charisma;
    public int dexterity;


    public Character(String characterName , int xp, int level) {
        super();
        this.isImmuneEarth = false;
        this.characterName = characterName;
        this.xp = xp;
        this.level = level;
        this.description = null;
        calculateAttributes();
    }

//    public Character(){
//        super(100 , 100);
//    }

    public abstract void calculateAttributes();

    public abstract int calculateDamage();

    public int calculateReceivedDamage(int incomingDamage) {
        int damageReduction = (strength + dexterity) / 10;
        return Math.max(0, incomingDamage - damageReduction);
    }

    public void addExperience(int xp) {
        this.xp += xp;
        System.out.println("You gained: " + "+" + xp + "xp");
        levelUp();

    }

    public void addExperience2(int xp) {
        this.xp += xp;
        System.out.println("You gained: " + "+" + xp + "xp");

    }

    private void levelUp() {
        this.level++;
        System.out.println(characterName + " has leveled up to level " + level + "!");
//        this.xp = 0;
        calculateAttributes();
    }

    public String getCharacterName() {
        return characterName;
    }

    public void setCharacterName(String characterName) {
        this.characterName = characterName;
    }

    public int getXp() {
        return xp;
    }

    public void setXp(int xp) {
        this.xp = xp;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public int getCharisma() {
        return charisma;
    }

    public void setCharisma(int charisma) {
        this.charisma = charisma;
    }

    public int getDexterity() {
        return dexterity;
    }

    public void setDexterity(int dexterity) {
        this.dexterity = dexterity;
    }

    public String toString() {
        return description +":" + "characterName=" + characterName + ", xp=" + xp + ", level=" + level;
    }

}
