/**
 * Represents a single playing card with a rank, suit, and blackjack value.
 */
class Card {
    private final String rank;
    private final String suit;
    private final int value;

    public Card(String rank, String suit, int value) {
        this.rank = rank;
        this.suit = suit;
        this.value = value;
    }

    public String getRank() {
        return rank;
    }

    public String getSuit() {
        return suit;
    }

    /**
     * Base blackjack value of the card. Aces are valued at 11 here;
     * Hand is responsible for demoting Aces to 1 when needed.
     */
    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return rank + suit;
    }
}
