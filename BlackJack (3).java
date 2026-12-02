import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Entry point for the game. Sets up console output and starts a
 * BlackJackGame. Each other class (Card, Deck, Hand, Participant,
 * Player, Dealer, BlackJackGame) lives in its own file.
 */
public class BlackJack {
    public static void main(String[] args) {
        // Force UTF-8 output so suit symbols (♠ ♥ ♦ ♣) render correctly
        // regardless of the host platform's default console encoding.
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        BlackJackGame game = new BlackJackGame();
        game.run();
    }
}
