import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Orchestrates a game of Blackjack: owns the deck and the two
 * participants, and drives the round-by-round flow.
 */
class BlackJackGame {
    private final Player player;
    private final Dealer dealer;
    private final Deck deck;
    private boolean keepPlaying;
    private final Scanner scanner;

    public BlackJackGame() {
        scanner = new Scanner(System.in);
        deck = new Deck();
        player = new Player("Player", 100);
        dealer = new Dealer();
        keepPlaying = true;
    }

    /**
     * Runs the main game loop, calling other methods as needed.
     */
    public void run() {
        System.out.println("  ");
        System.out.println("  Welcome to Black Jack!");
        System.out.println("  You start with " + player.getChips() + " chips.\n");

        try {
            while (keepPlaying) {
                playRound();

                if (player.getChips() <= 0) {
                    System.out.println("You're out of chips. Game over.");
                    break;
                }
                checkExit();
            }
        } catch (NoSuchElementException e) {
            // Input stream closed/ran out (e.g. redirected input, closed terminal).
            System.out.println("\nNo more input detected.");
        }

        System.out.println("Thanks for playing! Goodbye.");
        scanner.close();
    }

    /**
     * Plays a single round of blackjack: betting, dealing, player
     * turn, dealer turn, and resolution.
     */
    public void playRound() {
        placeBetFromInput();

        // Fresh deck and hands for the round
        deck.buildDeck();
        deck.shuffle();
        player.resetHand();
        dealer.resetHand();

        // Deal 2 cards each
        player.addCardToHand(deck.drawCard());
        dealer.addCardToHand(deck.drawCard());
        player.addCardToHand(deck.drawCard());
        dealer.addCardToHand(deck.drawCard());

        System.out.println("\n--- New Round ---");
        System.out.println(dealer.showHandHidden());
        System.out.println(player.showHand());

                if (player.hasBlackjack()) {
            dealer.revealHiddenCard();
            if (dealer.getHand().isBlackjack()) {
                System.out.println(dealer.showHand());
                System.out.println("Both have blackjack. Push!");
                player.pushBet();
            } else {
                System.out.println("BLACKJACK! You win!");
                player.winBet(2.5); // 3:2 payout plus original bet back
            }
            System.out.println("Chips: " + player.getChips());
            return;
        }

        boolean playerBust = playerTurn();

                if (!playerBust) {
            dealerTurn();
        } else {
            player.loseBet();
            System.out.println("Chips: " + player.getChips());
        }

    /**
     * Asks the player how much they want to bet before the round starts.
     */
    private void placeBetFromInput() {
        while (true) {
            System.out.print("You have " + player.getChips() + " chips. Place your bet: ");
            String input = scanner.nextLine().trim();
            try {
                int amount = Integer.parseInt(input);
                if (player.placeBet(amount)) {
                    break;
                }
                System.out.println("Enter a bet between 1 and " + player.getChips() + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    /**
     * Handles the player's turn. Returns true if the player busts.
     */
    private boolean playerTurn() {
        while (true) {
            System.out.print("\nHit or Stand? (h/s): ");
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("h")) {
                player.addCardToHand(deck.drawCard());
                int value = player.getHandValue();
                System.out.println(player.showHand());

                if (value > 21) {
                    System.out.println("Bust! You went over 21. Dealer wins.");
                    return true;
                } else if (value == 21) {
                    System.out.println("21! Standing automatically.");
                    return false;
                }
            } else if (input.equals("s")) {
                System.out.println("You stand with: " + player.getHand() + " = " + player.getHandValue());
                return false;
            } else {
                System.out.println("Please enter 'h' to hit or 's' to stand.");
            }
        }
    }

    /**
     * Handles the dealer's turn and determines the winner.
     */
    private void dealerTurn() {
        System.out.println("\n--- Dealer's Turn ---");
        dealer.revealHiddenCard();
        System.out.println(dealer.showHand());

        while (dealer.shouldHit()) {
            dealer.addCardToHand(deck.drawCard());
            System.out.println("Dealer hits: " + dealer.getHand() + " = " + dealer.getHandValue());
        }

        int playerScore = player.getHandValue();
        int dealerScore = dealer.getHandValue();

        System.out.println("\n--- Result ---");
        System.out.println("Your score:   " + playerScore);
        System.out.println("Dealer score: " + dealerScore);

        if (dealer.isBust()) {
            System.out.println("Dealer busts! You win!");
            player.winBet(2.0);
        } else if (playerScore > dealerScore) {
            System.out.println("You win!");
            player.winBet(2.0);
        } else if (dealerScore > playerScore) {
            System.out.println("Dealer wins.");
            player.loseBet();
        } else {
            System.out.println("Push!");
            player.pushBet();
        }

        System.out.println("Chips: " + player.getChips());
    }

    /**
     * Asks the player if they want to exit or keep playing.
     * If they want to exit, sets keepPlaying to false.
     */
    private void checkExit() {
        System.out.print("\nPlay again? (y/n): ");
        String input = scanner.nextLine().trim().toLowerCase();
        if (!input.equals("y")) {
            keepPlaying = false;
        }
    }
}
