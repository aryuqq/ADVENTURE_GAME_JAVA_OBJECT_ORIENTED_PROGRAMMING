package CLASE;

import java.io.Console;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import static CLASE.JsonInput.deserializeAccounts;

public class Game {
    private static Game instance;
    public Random rand = new Random();
    public Console console = System.console();
    public Account account;
    public Scanner sc = new Scanner(System.in);
    Character selectedCharacter;

    private Game() {}

    public static Game getInstance() {
        if (instance == null) {
            synchronized (Game.class) {
                if (instance == null) {
                    instance = new Game();
                }
            }
        }
        return instance;
    }

    public void run() throws InvalidCommandException {
        ArrayList<Account> accounts = deserializeAccounts();

        // Logare utilizator
        loginUser(accounts);

        // Selectare personaj
        selectedCharacter = selectCharacter();
    }

    public void loginUser(ArrayList<Account> accounts) {
        boolean exists = false;
        boolean is_logged_in = false;
        while (!is_logged_in) {
            String email = console.readLine("Email: ");
            String password = console.readLine("Password: ");

            for (int i = 0; i < accounts.size(); i++) {
                account = accounts.get(i);
                if (account.info_user.user_credentials.getEmail().equals(email)
                        && account.info_user.user_credentials.getEmail_password().equals(password)) {
                    exists = true;
                    account = accounts.get(i);
                }

                if (exists) {
                    System.out.println("Datele au fost introduse corect");
                    is_logged_in = true;
                    break;
                }
            }

            if (!exists) {
                System.out.println("Datele nu au fost introduse corect");
            }
        }
    }

    public Character selectCharacter() throws InvalidCommandException {
        System.out.println("Your character list: ");
        ArrayList<Character> list_char = new ArrayList<>();
        for (int i = 0; i < account.charater_list.size(); i++) {
            list_char.add(account.charater_list.get(i));
            System.out.println("Option " + i + ": " + account.charater_list.get(i).toString());
        }

        while (true) {
            System.out.println("Select your option:");
            try {
                int option = sc.nextInt();
                if (option >= 0 && option < list_char.size()) {
                    System.out.println("You selected this character: " + list_char.get(option).toString());
                    return list_char.get(option);
                } else {
                    throw new InvalidCommandException();
                }
            } catch (InvalidCommandException e) {
                System.out.println("Please select a valid character.");
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                sc.nextLine(); // Curăță bufferul scannerului
            }
        }
    }

    public void startgame() throws notAPosibbleMoveException, InvalidCommandException {

        while (true) {
            int lungime_tabla = rand.nextInt(4, 10);
            int latime_tabla = rand.nextInt(4, 10);
            Grid grid = Grid.create_map(lungime_tabla, latime_tabla);
            boolean next_level = false;
            while (!next_level) {
                grid.afiseazaTabla();
                System.out.println("Choose your move: [W]est, [N]orth, [S]outh, [E]ast");
                try {
                    String move = sc.next().toUpperCase();
                    switch (move) {
                        case "W":
                            grid.goWest();
                            System.out.println("You moved West. Current cell: " + grid.currentCell.toString());
                            break;
                        case "N":
                            grid.goNorth();
                            System.out.println("You moved North. Current cell: " + grid.currentCell.toString());
                            break;
                        case "S":
                            grid.goSouth();
                            System.out.println("You moved South. Current cell: " + grid.currentCell.toString());
                            break;
                        case "E":
                            grid.goEast();
                            System.out.println("You moved East. Current cell: " + grid.currentCell.toString());
                            break;
                        default:
                            throw new InvalidCommandException();
                    }
                } catch (notAPosibbleMoveException e) {
                    System.out.println("Please choose another direction.");
                } catch (InvalidCommandException e) {
                    System.out.println("Please enter a valid direction.");
                    continue;
                }

                if (grid.currentCell.getType() == Cell.CellEntityType.SANCTOAR) {
                    System.out.println("You have entered a Sanctuary! Regenerating health and mana...");
                    selectedCharacter.regenerateHealth(rand.nextInt(20, 50));
                    selectedCharacter.regenerateMana(rand.nextInt(20, 50));
                    System.out.println("Current health: " + selectedCharacter.getCurrent_health());
                    System.out.println("Current mana: " + selectedCharacter.getCurrent_mana());
                }

                if (grid.currentCell.getType() == Cell.CellEntityType.INAMIC) {
                    System.out.println("You have encountered an Enemy!");
                    Enemy enemy = new Enemy();
                    System.out.println("Enemy status: " + enemy.toString());
                    System.out.println("Your current status: " + "Health: " + selectedCharacter.getCurrent_health() + " Mana: " + selectedCharacter.getCurrent_mana());

                    while (enemy.getCurrent_health() > 0 && selectedCharacter.getCurrent_health() > 0) {
                        System.out.println("Choose your action: [A]ttack / [U]se Ability");
                        try {
                            String action = sc.next().toUpperCase();
                            switch (action) {
                                case "A":
                                    System.out.println("Execute normal attack");
                                    int damagetoenemy = selectedCharacter.getDamage();
                                    enemy.reciveDamage(damagetoenemy);
                                    System.out.println("You dealt " + damagetoenemy + " damage to the enemy.");
                                    break;
                                case "U":
                                    System.out.println("Your abilities are: " + selectedCharacter.Printabilitys());
                                    System.out.println("Choose your ability: ");
                                    int abilityIndex = sc.nextInt();
                                    if (abilityIndex < 0 || abilityIndex >= selectedCharacter.ability_list.size()) {
                                        throw new InvalidCommandException();
                                    }
                                    selectedCharacter.useAbility(selectedCharacter.ability_list.get(abilityIndex), enemy);
                                    break;
                                default:
                                    throw new InvalidCommandException();
                            }
                        } catch (InvalidCommandException e) {
                            System.out.println("Please try again.");
                        } catch (Exception e) {
                            System.out.println("Invalid input. Please enter a valid option.");
                            sc.nextLine(); // Curăță bufferul scannerului
                        }

                        if (enemy.getCurrent_health() <= 0) {
                            System.out.println("Enemy defeated!");
                            selectedCharacter.regenerateHealth(selectedCharacter.current_health );
                            selectedCharacter.current_mana = selectedCharacter.max_mana;
                            selectedCharacter.addExperience2(rand.nextInt(0 , 20));
                            System.out.println("Your current status: " + "Health: " + selectedCharacter.getCurrent_health() + " Mana: " + selectedCharacter.getCurrent_mana());
                            break;
                        }

                        System.out.println("Your current status: " + "Health: " + selectedCharacter.getCurrent_health() + " Mana: " + selectedCharacter.getCurrent_mana());

                        System.out.println("Enemy attacks now...");
                        boolean enemyAction = rand.nextBoolean();
                        if (enemyAction) {
                            int enemyAbilityIndex = rand.nextInt(0, enemy.ability_list.size());
                            enemy.useAbility(enemy.ability_list.get(enemyAbilityIndex), selectedCharacter);
                        } else {
                            selectedCharacter.reciveDamage(enemy.getDamage());
                        }

                        System.out.println("Your current status: " + "Health: " + selectedCharacter.getCurrent_health() + " Mana: " + selectedCharacter.getCurrent_mana());
                    }
                }


                if (selectedCharacter.current_health <= 0) {
                    System.out.println("Game over. Would you like to select another character? [Y/N]");
                    String response = sc.next();
                    if (response.equalsIgnoreCase("Y")) {
                        selectedCharacter = selectCharacter();
                        selectedCharacter.current_health = selectedCharacter.max_health;
                        selectedCharacter.current_mana = selectedCharacter.max_mana;
                        break;
                    } else {
                        System.out.println("Exiting game...");
                        System.exit(0);
                    }
                }

                if (grid.currentCell.getType() == Cell.CellEntityType.PORTAL) {
                    System.out.println("Next level");
                    next_level = true;
                    selectedCharacter.addExperience(selectedCharacter.level * 5);
                    System.out.println(selectedCharacter.toString());
                }
            }
        }
    }

    public void startgame2() throws notAPosibbleMoveException, InvalidCommandException {
        while (true) {
            Grid grid = Grid.create_map_harcodat(5 , 5);
            boolean next_level = false;
            while (!next_level) {
                grid.afiseazaTabla();
                System.out.println("Choose your move: [W]est, [N]orth, [S]outh, [E]ast");
                try {
                    String move = sc.next().toUpperCase();
                    switch (move) {
                        case "W":
                            grid.goWest();
                            System.out.println("You moved West. Current cell: " + grid.currentCell.toString());
                            break;
                        case "N":
                            grid.goNorth();
                            System.out.println("You moved North. Current cell: " + grid.currentCell.toString());
                            break;
                        case "S":
                            grid.goSouth();
                            System.out.println("You moved South. Current cell: " + grid.currentCell.toString());
                            break;
                        case "E":
                            grid.goEast();
                            System.out.println("You moved East. Current cell: " + grid.currentCell.toString());
                            break;
                        default:
                            throw new InvalidCommandException();
                    }
                } catch (notAPosibbleMoveException e) {
                    System.out.println("Please choose another direction.");
                } catch (InvalidCommandException e) {
                    System.out.println("Please enter a valid direction.");
                    continue;
                }

                if (grid.currentCell.getType() == Cell.CellEntityType.SANCTOAR) {
                    System.out.println("You have entered a Sanctuary! Regenerating health and mana...");
                    selectedCharacter.regenerateHealth(rand.nextInt(20, 50));
                    selectedCharacter.regenerateMana(rand.nextInt(20, 50));
                    System.out.println("Current health: " + selectedCharacter.getCurrent_health());
                    System.out.println("Current mana: " + selectedCharacter.getCurrent_mana());
                }

                if (grid.currentCell.getType() == Cell.CellEntityType.INAMIC) {
                    System.out.println("You have encountered an Enemy!");
                    Enemy enemy = new Enemy();
                    System.out.println("Enemy status: " + enemy.toString());
                    System.out.println("Your current status: " + selectedCharacter.toString());

                    while (enemy.getCurrent_health() > 0 && selectedCharacter.getCurrent_health() > 0) {
                        System.out.println("Choose your action: [A]ttack / [U]se Ability");
                        System.out.println("Your current status: " + selectedCharacter.toString());
                        try {
                            String action = sc.next().toUpperCase();
                            switch (action) {
                                case "A":
                                    System.out.println("Execute normal attack");
                                    int damagetoenemy = selectedCharacter.getDamage();
                                    enemy.reciveDamage(damagetoenemy);
                                    System.out.println("You dealt " + damagetoenemy + " damage to the enemy.");
                                    break;
                                case "U":
                                    System.out.println("Your abilities are: " + selectedCharacter.Printabilitys());
                                    System.out.println("Choose your ability: ");
                                    int abilityIndex = sc.nextInt();
                                    if (abilityIndex < 0 || abilityIndex >= selectedCharacter.ability_list.size()) {
                                        throw new InvalidCommandException();
                                    }
                                    selectedCharacter.useAbility(selectedCharacter.ability_list.get(abilityIndex), enemy);
                                    break;
                                default:
                                    throw new InvalidCommandException();
                            }
                        } catch (InvalidCommandException e) {
                            System.out.println("Please try again.");
                        } catch (Exception e) {
                            System.out.println("Invalid input. Please enter a valid option.");
                            sc.nextLine(); // Curăță bufferul scannerului
                        }

                        if (enemy.getCurrent_health() <= 0) {
                            System.out.println("Enemy defeated!");
                            System.out.println("Your current status: " + selectedCharacter.toString());

                            break;
                        }

                        System.out.println("Enemy attacks now...");
                        boolean enemyAction = rand.nextBoolean();
                        if (enemyAction) {
                            int enemyAbilityIndex = rand.nextInt(0, enemy.ability_list.size());
                            enemy.useAbility(enemy.ability_list.get(enemyAbilityIndex), selectedCharacter);
                        } else {
                            selectedCharacter.reciveDamage(enemy.getDamage());
                        }

                        System.out.println("Your current status: " + selectedCharacter.toString());
                    }
                }

                if (selectedCharacter.current_health <= 0) {
                    System.out.println("Game over. Would you like to select another character? [Y/N]");
                    String response = sc.next();
                    if (response.equalsIgnoreCase("Y")) {
                        selectedCharacter = selectCharacter();
                        selectedCharacter.current_health = selectedCharacter.max_health;
                        selectedCharacter.current_mana = selectedCharacter.max_mana;
                        break;
                    } else {
                        System.out.println("Exiting game...");
                        System.exit(0);
                    }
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

    public static void main(String[] args) throws notAPosibbleMoveException, InvalidCommandException {
        Game game = Game.getInstance();;
        game.run();
        game.startgame();
    }
}
