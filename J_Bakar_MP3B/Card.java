public class Card {
    // Suit constants
    public static final int HEARTS = 0;
    public static final int SPADES = 1;
    public static final int CLUBS = 2;
    public static final int DIAMONDS = 3;

    // Value constants
    public static final int JACK = 11;
    public static final int QUEEN = 12;
    public static final int KING = 13;
    public static final int ACE = 14;

    private int m_value;
    private int m_suit;

    public Card() {
        m_value = ACE;
        m_suit = SPADES;
    }


    public Card(int value, int suit) {
        m_value = value;
        m_suit = suit;
    }

    public Card(Card other) {
        m_value = other.m_value;
        m_suit = other.m_suit;
    }


    public int getValue() {
        return m_value;
    }

    public int getSuit() {
        return m_suit;
    }


    public void setValue(int value) {
        m_value = value;
    }

    public void setSuit(int suit) {
        m_suit = suit;
    }

    public String toString() {
        return getValueString() + " of " + getSuitString();
    }

    private String getValueString() {
        if (m_value == JACK) return "Jack";
        if (m_value == QUEEN) return "Queen";
        if (m_value == KING) return "King";
        if (m_value == ACE) return "Ace";
        return String.valueOf(m_value);
    }

    private String getSuitString() {
        if (m_suit == HEARTS) return "Hearts";
        if (m_suit == SPADES) return "Spades";
        if (m_suit == CLUBS) return "Clubs";
        if (m_suit == DIAMONDS) return "Diamonds";
        return "Unknown";
    }

    // equals method (ignores suit)
    public boolean equals(Object obj) {
        if (obj instanceof Card) {
            Card other = (Card) obj;
            return this.m_value == other.m_value;
        }
        return false;
    }
}
