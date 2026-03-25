package CLASE;

public class MainHardcodat {
    public static void main(String[] args) throws notAPosibbleMoveException, InvalidCommandException {
        // Creează un Grid de 10x10
        System.out.println("Atentie asta este un joc harcodat!");
        Grid harta = Grid.create_map_harcodat(5, 5);
        Game game = Game.getInstance();;
        game.run();
        game.startgame2();

    }
}
