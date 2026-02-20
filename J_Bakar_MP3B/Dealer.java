import java.util.LinkedList;

public class Dealer {
    private Deck m_deck;
    private LinkedList<Card> m_passedCards;

    // Default constructor
    public Dealer() {
        m_deck = new Deck();
        m_passedCards = new LinkedList<>();
    }

    // Deals n random cards from the deck, then passed cards if deck is empty
    public LinkedList<Card> deals(int n) {
        LinkedList<Card> hand = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            Card dealt = m_deck.deal();
            if (dealt == null && !m_passedCards.isEmpty()) {
                dealt = m_passedCards.removeFirst();
            }
            if (dealt != null) {
                hand.add(dealt);
            } else {
                break; // No more cards to deal
            }
        }

        return hand;
    }

    // Adds a card to the passed pile
    public void passCard(Card c) {
        if (c != null) {
            m_passedCards.add(c);
        }
    }

    // Returns number of remaining cards in both deck and passed pile
    public int size() {
        return m_deck.size() + m_passedCards.size();
    }

    // Returns string of the current deck and passed cards
    public String toString() {
        return m_deck.toString() +  m_passedCards.toString();
    }
}
