package CLASE;

import INTERFATE.Battle;

import java.util.ArrayList;
import java.util.Random;

abstract class Entity implements Battle {
   public ArrayList<Spell> ability_list;
   public int current_health , current_mana , max_health , max_mana;
   public boolean isImmuneFire , isImmuneIce , isImmuneEarth;

   public Entity(int max_health, int max_mana, boolean isImmuneFire, boolean isImmuneIce, boolean isImmuneEarth) {
      this.max_health = max_health;
      this.max_mana = max_mana;
      this.isImmuneFire = isImmuneFire;
      this.isImmuneIce = isImmuneIce;
      this.isImmuneEarth = isImmuneEarth;
      ability_list = new ArrayList<>();
   }

   public Entity(){
      ability_list = new ArrayList<>();
   }

   public Entity(int max_health , int max_mana , int current_health , int current_mana){
      this.max_health = max_health;
      this.max_mana = max_mana;
      this.current_health = current_health;
      this.current_mana = current_mana;
      ability_list = new ArrayList<>();
   }

   public boolean isImmuneFire() {
      return isImmuneFire;
   }

   public boolean isImmuneIce() {
      return isImmuneIce;
   }

   public boolean isImmuneEarth() {
      return isImmuneEarth;
   }

   public void setImmuneFire(boolean immuneFire) {
      isImmuneFire = immuneFire;
   }

   public void setImmuneIce(boolean immuneIce) {
      isImmuneIce = immuneIce;
   }

   public void setImmuneEarth(boolean immuneEarth) {
      isImmuneEarth = immuneEarth;
   }

   public void setCurrent_health(int current_health) {
      this.current_health = current_health;
   }

   public void setCurrent_mana(int current_mana) {
      this.current_mana = current_mana;
   }

   public void setCurrent_Health(int current_health) {
      this.current_health = current_health;
   }

   public void setCurrent_Mana(int current_mana) {
      this.current_mana = current_mana;
   }

   public void setMax_health(int max_health) {
      this.max_health = max_health;
   }

   public void setMax_mana(int max_mana) {
      this.max_mana = max_mana;
   }

   public int getCurrent_health() {
      return current_health;
   }

   public int getCurrent_mana() {
      return current_mana;
   }

   public int getMax_health() {
      return max_health;
   }

   public int getMax_mana() {
      return max_mana;
   }

   public void regenerateHealth(int bonusHealth){
      this.current_health += bonusHealth;
      if(this.current_health > max_health){
         this.current_health = max_health;
      }
   }

   public void regenerateMana(int bonusMana){
      this.current_mana += bonusMana;
      if(this.current_mana > max_mana){
         this.current_mana = max_mana;
      }

   }

   public void useAbility(Spell ability, Entity enemy) {
      if (current_mana < ability.getManaCost()) {
         System.out.println("Not enough mana to use this ability.");
         System.out.println("Execute normal attack");
         int damagetoenemy = getDamage();
         enemy.reciveDamage(damagetoenemy);
         System.out.println("Normal attack damage : " + damagetoenemy );
         return;
      }

      String abilityType = ability.getType();
      if ((abilityType.equals("Fire") && enemy.isImmuneFire()) ||
              (abilityType.equals("Ice") && enemy.isImmuneIce()) ||
              (abilityType.equals("Earth") && enemy.isImmuneEarth())) {
         System.out.println("Enemy is immune to " + abilityType + " attacks!");
         System.out.println("Execute normal attack");
         int damagetoenemy = getDamage();
         enemy.reciveDamage(damagetoenemy);
         System.out.println("Normal attack damage : " + damagetoenemy );
         return;
      }

      setCurrent_Mana(this.current_mana - ability.getManaCost());

      int damage_ability = ability.getDamage();

      enemy.reciveDamage(damage_ability);
      removeAbility(ability);
      System.out.println("Ability damage : " + damage_ability);
      System.out.println("Ability used" + ability.toString());

   }

   public void addAbility(Spell ability) {
      ability_list.add(ability);
   }

   public void removeAbility(Spell ability) {
      ability_list.remove(ability);
   }

   public String Printabilitys(){
     StringBuilder printlist = new StringBuilder();
     printlist.append("Your abilities are:\n");
     for(Spell s : ability_list){
        printlist.append(s.toString());
        printlist.append("\n");
     }
     return printlist.toString();
   }

}
