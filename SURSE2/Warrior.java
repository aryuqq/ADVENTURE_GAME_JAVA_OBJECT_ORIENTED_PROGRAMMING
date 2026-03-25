package CLASE;

import java.io.Console;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import static CLASE.JsonInput.deserializeAccounts;

public class Warrior extends Character{
    Random rand;
    Ice ability1;
    Fire ability2;
    Earth ability3;
    int damage1 , damage2 , damage3 , manacost1 , manacost2 , manacost3;

    public Warrior(String cname , int experience , int lvl){
        super(cname , experience , lvl);
        this.isImmuneFire = true;
        this.isImmuneEarth = false;
        this.isImmuneIce = false;
        rand = new Random();
        this.current_health = 100;
        this.current_mana = 100;
        this.max_mana = 100;
        this.max_health = 100;
        this.description = "WARRIOR";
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
        this.strength = this.level * 5;
        this.dexterity = this.level * 2;
        this.charisma = this.level * 2;
    }


    @Override
    public int calculateDamage() {
        return this.strength * 5;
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


    public static class Test {
        Random rand = new Random();
        public void run() {

        }

        public static void main(String[] args) throws notAPosibbleMoveException {
            int viatabonus;
            int mana;
            Random rand = new Random();
            ArrayList<Account> accounts = deserializeAccounts();
    //        int eu = 0;
            boolean is_loged_in = false;
            boolean game_over = false;
            Console console;
            String email;
            String password;
            boolean exists = false;
            Account account = null;
            while(!is_loged_in) {
                console = System.console();
                email = console.readLine("Email: ");
                password = console.readLine("Password: ");


                for (int i = 0; i < accounts.size(); i++) {
                    account = accounts.get(i);
                    if (account.info_user.user_credentials.getEmail().equals(email) && account.info_user.user_credentials.getEmail_password().equals(password)) {
                        exists = true;
                        account = accounts.get(i);
                    }

                    if (exists) {
                        System.out.println("Datele au fost introduse corect");
                        is_loged_in = true;
                        break;
                    }
                }


                if (!exists) {
                    System.out.println("Datele nu au fost introduse corect");
                }
            }

            while(true) {
                game_over = false;
                System.out.println("Your character list: ");
                ArrayList<Character> list_char = new ArrayList<>();
                for (int i = 0; i < account.charater_list.size(); i++) {
                    list_char.add(account.charater_list.get(i));
                    System.out.println("Option" + i + ":" + account.charater_list.get(i).toString());
                }

                System.out.println("Select option\n");

                Scanner sc = new Scanner(System.in);
                Character selectedCharacter;
                int option = sc.nextInt();
                selectedCharacter = list_char.get(option);
                System.out.println("You selected this character: " + selectedCharacter.toString());

    //        Random rand = new Random();
                int lungime_tabla;
                int latime_tabla;
                while (!game_over) {
                    lungime_tabla = rand.nextInt(4, 10);
                    latime_tabla = rand.nextInt(4, 10);
                    Grid grid = Grid.create_map(6, 4);
                    boolean next_level = false;
                    while (!next_level) {
                        grid.afiseazaTabla();
                        System.out.println("Choose your move:");
                        String move = sc.next();
                        System.out.println("You selected " + move + ".");
                        switch (move) {
                            case "W":
                                grid.goWest();
                                System.out.println("casuta este de tipul: " + grid.currentCell.toString());
                                break;
                            case "N":
                                grid.goNorth();
                                System.out.println("casuta este de tipul: " + grid.currentCell.toString());
                                break;
                            case "S":
                                grid.goSouth();
                                System.out.println("casuta este de tipul: " + grid.currentCell.toString());
                                break;
                            case "E":
                                grid.goEast();
                                System.out.println("casuta este de tipul: " + grid.currentCell.toString());
                                break;
                            default:
                                System.out.println("Invalid move");

                        }

                        if (grid.currentCell.getType() == Cell.CellEntityType.SANCTOAR) {
                            System.out.println("You have entered a Sanctuary! Regenerating health and mana...");
                            selectedCharacter.regenerateHealth(rand.nextInt(20, 50));
                            selectedCharacter.regenerateMana(rand.nextInt(20, 50));
                            System.out.println("Current health: " + selectedCharacter.getCurrent_health());
                            System.out.println("Current mana: " + selectedCharacter.getCurrent_mana());
                        }

                        if (grid.currentCell.getType() == Cell.CellEntityType.INAMIC) {
                            rand = new Random();
                            System.out.println("You have encountered an Enemy!");
                            Enemy enemy = new Enemy();
                            System.out.println("Enemy status: " + enemy.toString());
                            System.out.println("You need to attack first");
                            while (enemy.getCurrent_health() > 0 && selectedCharacter.getCurrent_health() > 0) {
                                System.out.println("Choose your action: [A]ttack / [U]se Ability");
                                String action = sc.next();
                                switch (action) {
                                    case "A":
                                        System.out.println("Execute normal attack");
                                        int damagetoenemy = selectedCharacter.getDamage();
                                        enemy.reciveDamage(damagetoenemy);
                                        System.out.println("You gave " + damagetoenemy + " damage to the enemy");
                                        System.out.println("Enemy status: " + "health " + enemy.current_health + " mana :" + enemy.current_mana);
                                        System.out.println("Your status: " + "health " + selectedCharacter.current_health + " mana :" + selectedCharacter.current_mana);
                                        break;
                                    case "U":
                                        System.out.println("Your abilities are: ");
                                        System.out.println(selectedCharacter.Printabilitys());
                                        System.out.println("Choose your ability: ");
                                        int chooseability = sc.nextInt();
                                        selectedCharacter.useAbility(selectedCharacter.ability_list.get(chooseability), enemy);
                                        System.out.println("Enemy status: " + "health " + enemy.current_health + " mana :" + enemy.current_mana);
                                        System.out.println("Your status: " + "health " + selectedCharacter.current_health + " mana :" + selectedCharacter.current_mana);
                                        break;

                                }

                                System.out.println("Enemy attacks now.....");
                                boolean enemyaction = rand.nextBoolean();
                                if (enemyaction) {
                                    int enemychooseability = rand.nextInt(0, enemy.ability_list.size() - 1);
                                    enemy.useAbility(enemy.ability_list.get(enemychooseability), selectedCharacter);
                                    System.out.println("Enemy status: " + "health " + enemy.current_health + " mana :" + enemy.current_mana);
                                    System.out.println("Your status: " + "health " + selectedCharacter.current_health + " mana :" + selectedCharacter.current_mana);
                                } else {
                                    System.out.println("Enemu chooses a normal attack");
                                    int damage = enemy.getDamage();
                                    selectedCharacter.reciveDamage(damage);
                                    System.out.println("Enemy status: " + "health " + enemy.current_health + " mana :" + enemy.current_mana);
                                    System.out.println("Your status: " + "health " + selectedCharacter.current_health + " mana :" + selectedCharacter.current_mana);
                                }

                            }
                        }

                        if (selectedCharacter.current_health <= 0) {
                            System.out.println("Game over");
                            game_over = true;
                            break;
                        }

                        if (grid.currentCell.getType() == Cell.CellEntityType.PORTAL) {
                            System.out.println("Next level");
                            next_level = true;
                            selectedCharacter.addExperience(selectedCharacter.getXp());
                            System.out.println(selectedCharacter.toString());
                        }
                    }


                }

            }













        }

    }
}
