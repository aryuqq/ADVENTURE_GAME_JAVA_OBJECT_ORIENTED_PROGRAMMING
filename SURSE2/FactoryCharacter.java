package CLASE;

public class FactoryCharacter {
    public static Character createCharacter( String profession , String name , int experience , int lvl) {
        switch (profession) {
            case "Warrior":
                return new Warrior(name,experience,lvl);
            case "Mage":
                return new Mage(name,experience,lvl);
            case "Rogue":
                return new Rogue(name,experience,lvl);
            default:
                throw new IllegalArgumentException("Invalid profession");
        }
    }
}
