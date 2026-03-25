package CLASE;

abstract class Spell {
    private int damage;
    private int manaCost;
    private String spellName;
    private String type;

    public Spell(int damage, int manaCost , String spellName , String type) {
        this.damage = damage;
        this.manaCost = manaCost;
        this.spellName = spellName;
        this.type = type;
    }

    public Spell(int damage, int manaCost , String spellName) {
        this.damage = damage;
        this.manaCost = manaCost;
        this.spellName = spellName;
    }

    public int getDamage() {
        return damage;
    }

    public int getManaCost() {
        return manaCost;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public void setManaCost(int manaCost) {
        this.manaCost = manaCost;
    }

    public String getSpellName() {
        return spellName;
    }

    public void setSpellName(String spellName) {
        this.spellName = spellName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }


    public String toString() {
        return "Spellname: " + spellName + " Type " + type + " Damage "+ damage + " Mana cost " + manaCost ;
    }


}
