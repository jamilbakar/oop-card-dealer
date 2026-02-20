import java.util.LinkedList;
import java.util.Random;

public class Game {
    private Player[] players;
    private Dealer dealer;
    private static int nSpoons;

    public Game() {
        this(4);
    }

    public Game(int numPlayers) {
        players = new Player[numPlayers];
        dealer = new Dealer();
        nSpoons = numPlayers - 1;

        for (int i = 0; i < numPlayers; i++) {
            players[i] = new Player(i + 1, dealer);
        }
    }

    public int play() {
        LinkedList<Card> deal = dealer.deals(1);
        if (deal.isEmpty()) {
            System.out.println("Not enough cards to start the game.");
            return -1;
        }

        Card passedCard = deal.getFirst();
        int rounds = 0;

        while (nSpoons > 0) {
            rounds++;
            System.out.println("\n----- Round " + rounds + " -----");
        
            Card initialCard = passedCard;
            for (int i = 0; i < players.length; i++) {
                System.out.println("Player " + players[i].getPlayerNum() + " hand: " + players[i].getHand());
        
                passedCard = players[i].takeTurn(passedCard);
        
                if (players[i].hasSpoon() && nSpoons > 0) {
                    System.out.println(">>> Player " + players[i].getPlayerNum() + " triggered a spoon rush!");
                    triggerSpoonRush(i);
                    break;
                }
            }
        
            // If card was not taken by anyone, send to passed pile
            if (passedCard == initialCard) {
                dealer.passCard(passedCard);
                passedCard = null; // Reset for next round
            }
        }
        

        for (Player p : players) {
            if (!p.hasSpoon()) {
                System.out.println("Player " + p.getPlayerNum() + " lost!");
                return p.getPlayerNum();
            }
        }

        return -1;
    }

    private void triggerSpoonRush(int startingPlayer) {
        Random rand = new Random();
        for (int i = 1; i < players.length; i++) {
            int idx = (startingPlayer + i) % players.length;
            if (!players[idx].hasSpoon()) {
                if (rand.nextInt(100) < 33 && nSpoons > 0) {
                    players[idx].stealSpoon();
                }
            }
        }
    }

    public static int getSpoons() {
        return nSpoons;
    }

    public static void decrementSpoons() {
        if (nSpoons > 0) {
            nSpoons--;
        }
    }

    public Player[] getPlayers() { return players; }
    public Dealer getDealer() { return dealer; }
}
