import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A standard 52-card deck that can be built, shuffled, and drawn from.
 */
class Deck {
    private List<Card> cards;

    public Deck() {
        cards = freshDeck();
    }

    /**
     * Builds (or rebuilds) a fresh, standard 52-card deck.
     */
    public void buildDeck() {
        cards = freshDeck();
    }

    private static List<Card> freshDeck() {
        List<Card> freshCards = new ArrayList<>();
        String[] suits = {"\u2660", "\u2665", "\u2666", "\u2663"}; // ♠ ♥ ♦ ♣
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};

        for (String suit : suits) {
            for (String rank : ranks) {
                freshCards.add(new Card(rank, suit, rankValue(rank)));
            }
        }
        return freshCards;
    }

    /**
     * Shuffles the deck in place.
     */
    public void shuffle() {
        Collections.shuffle(cards);
    }

    /**
     * Draws (removes and returns) the top card of the deck.
     * Rebuilds and reshuffles automatically if the deck runs out.
     */
    public Card drawCard() {
        if (isEmpty()) {
            buildDeck();
            shuffle();
        }
        return cards.removeFirst();
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    private static int rankValue(String rank) {
        return switch (rank) {
            case "J", "Q", "K" -> 10;
            case "A" -> 11;
            default -> Integer.parseInt(rank);
        };
    }
}
