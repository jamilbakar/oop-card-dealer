import java.util.LinkedList;
import java.util.Random;

public class Deck {
    private LinkedList<Card> m_cards;

    public Deck() {
        m_cards = new LinkedList<>();
        for (int suit = Card.HEARTS; suit <= Card.DIAMONDS; suit++) {
            for (int value = 2; value <= Card.ACE; value++) {
                m_cards.add(new Card(value, suit));
            }
        }
    }

    // Copy constructor
    public Deck(Deck other) {
        m_cards = new LinkedList<>();
        for (Card c : other.m_cards) {
            m_cards.add(new Card(c));
        }
    }

    // Returns the number of cards in the deck
    public int size() {
        return m_cards.size();
    }

    // Returns a string of all cards in the deck
    public String toString() {
        return m_cards.toString();
    }

    // Removes and returns a random card from the deck
    public Card deal() {
        if (m_cards.isEmpty()) {
            return null; // Deck is empty, return null
        }
        Random rand = new Random();
        int index = rand.nextInt(m_cards.size()); // Get random index
        return m_cards.remove(index); // Remove and return the card at that index
    }
}
