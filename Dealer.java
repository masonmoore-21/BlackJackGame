/**
 * The dealer. Adds the "hole card" (hidden first card) behavior and
 * the fixed house rule for when to keep hitting.
 */
class Dealer extends Participant {
    private boolean hiddenCardRevealed;

    public Dealer() {
        super("Dealer");
        this.hiddenCardRevealed = false;
    }

    public void revealHiddenCard() {
        hiddenCardRevealed = true;
    }

    public boolean isHiddenCardRevealed() {
        return hiddenCardRevealed;
    }

    /**
     * House rule: the dealer must keep hitting while the hand value is
     * below 17.
     */
    public boolean shouldHit() {
        return getHandValue() < 17;
    }

    /**
     * Shows only the first card while the hole card is still hidden;
     * shows the full hand once revealed.
     */
    public String showHandHidden() {
        if (hiddenCardRevealed || hand.getCards().isEmpty()) {
            return showHand();
        }
        return name + " shows: " + hand.getCards().get(0) + " and [hidden]";
    }

    @Override
    public void resetHand() {
        super.resetHand();
        hiddenCardRevealed = false;
    }
}
