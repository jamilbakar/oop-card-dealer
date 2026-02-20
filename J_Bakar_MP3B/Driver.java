public class Driver {
    public static void main(String[] args) {
        System.out.println("Starting a game of Spoons...\n");

        Game game = new Game(5); // You can change to new Game(5) etc.
        int loser = game.play(); // Run the game

        System.out.println("\nGame over! Player " + loser + " lost the game.");
    }
}
