/**
 * A human player. Adds chip/bet tracking on top of the shared
 * Participant behavior (hand management, hand value, etc.).
 */
class Player extends Participant {
    private int chips;
    private int currentBet;

    public Player(String name, int chips) {
        super(name);
        this.chips = chips;
        this.currentBet = 0;
    }

    /**
     * Places a bet, deducting it from the player's chip stack.
     * Does nothing if the player cannot cover the amount.
     *
     * @return true if the bet was placed successfully
     */
    public boolean placeBet(int amount) {
        if (amount <= 0 || amount > chips) {
            return false;
        }
        currentBet = amount;
        chips -= amount;
        return true;
    }

    /**
     * Pays out winnings for the current bet (e.g. 2x on a win) and
     * resets the bet back to zero.
     */
    public void winBet(double multiplier) {
        chips += (int) Math.round(currentBet * multiplier);
        currentBet = 0;
    }

    /**
     * Clears the current bet with no payout (a loss).
     */
    public void loseBet() {
        currentBet = 0;
    }

    /**
     * Returns the current bet to the player (a push).
     */
    public void pushBet() {
        chips += currentBet;
        currentBet = 0;
    }

    public int getChips() {
        return chips;
    }

    public int getCurrentBet() {
        return currentBet;
    }

    public boolean hasBlackjack() {
        return hand.isBlackjack();
    }
}
