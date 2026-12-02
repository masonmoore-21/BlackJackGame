/**
 * Abstract superclass for anyone who holds a hand of cards in the game
 * (a human Player or the Dealer). Shared state and behavior live here;
 * Player and Dealer add their own specialized rules.
 */
abstract class Participant {
    protected String name;
    protected Hand hand;

    public Participant(String name) {
        this.name = name;
        this.hand = new Hand();
    }

    public void addCardToHand(Card card) {
        hand.addCard(card);
    }

    public int getHandValue() {
        return hand.calculateValue();
    }

    public Hand getHand() {
        return hand;
    }

    public String getName() {
        return name;
    }

    public boolean isBust() {
        return hand.isBust();
    }

    /**
     * Full, un-hidden view of this participant's hand and value.
     */
    public String showHand() {
        return name + "'s hand: " + hand + " = " + hand.calculateValue();
    }

    public void resetHand() {
        hand.clear();
    }
}
