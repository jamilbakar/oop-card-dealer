import java.util.LinkedList;
import java.util.Random;

public class Player {
    private int playerNum;
    private LinkedList<Card> hand;
    private boolean hasSpoon;

    public Player(int playerNum, Dealer dealer) {
        this.playerNum = playerNum;
        this.hand = dealer.deals(4);
        this.hasSpoon = false;
    }

    public Player(int playerNum, LinkedList<Card> hand) {
        this.playerNum = playerNum;
        this.hand = hand;
        this.hasSpoon = false;
    }

    public Card takeTurn(Card passedCard) {
        System.out.println("Player " + playerNum + " received: " + passedCard);

        hand.add(passedCard);

        // Count occurrences of each card value
        java.util.Map<Integer, Integer> valueCount = new java.util.HashMap<>();
        for (Card card : hand) {
            valueCount.put(card.getValue(), valueCount.getOrDefault(card.getValue(), 0) + 1);
        }

        // Choose card with lowest occurrence to pass
        Card cardToPass = hand.getFirst();
        int minCount = Integer.MAX_VALUE;
        for (Card card : hand) {
            int count = valueCount.get(card.getValue());
            if (count < minCount) {
                minCount = count;
                cardToPass = card;
            }
        }

        boolean removed = hand.removeFirstOccurrence(cardToPass);

        System.out.println("Player " + playerNum + " passed: " + cardToPass);

        if (checkFourOfAKind()) {
            System.out.println("Player " + playerNum + " has 4 of a kind!");
            stealSpoon();
        }

        return cardToPass;
    }

    private boolean checkFourOfAKind() {
        java.util.Map<Integer, Integer> valueCount = new java.util.HashMap<>();
        for (Card card : hand) {
            valueCount.put(card.getValue(), valueCount.getOrDefault(card.getValue(), 0) + 1);
        }
        for (int count : valueCount.values()) {
            if (count == 4) {
                return true;
            }
        }
        return false;
    }
            }
            if (count == 4){
                return true;
            }
            }
            return false;
        }

    public void stealSpoon() {
        if (!hasSpoon && Game.getSpoons() > 0) {
            hasSpoon = true;
            Game.decrementSpoons();
            System.out.println(">>> Player " + playerNum + " stole a spoon! Spoons left: " + Game.getSpoons());
        }
    }

    // Accessors
    public int getPlayerNum() { return playerNum; }
    public LinkedList<Card> getHand() { return hand; }
    public boolean hasSpoon() { return hasSpoon; }
}