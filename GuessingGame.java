import java.util.*;

public class GuessingGame {

    private String playerName;
    private int secretNumber;
    private int attempts;
    private final int MAX_ATTEMPTS = 10;
    private final int MIN = 1;
    private final int MAX = 100;

    Scanner input = new Scanner(System.in);
    Random random = new Random();

    // Display welcome message
    public void displayWelcome() {
        System.out.println("========================================");
        System.out.println("    WELCOME TO THE GUESSING GAME!");
        System.out.println("========================================");
        System.out.println("Hello, " + playerName + "!");
        System.out.println("\nI'm thinking of a number between " + MIN + " and " + MAX + ".");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts to guess it.");
        System.out.println("I'll give you a hint after each guess.\n");
        System.out.println("Let's begin!");
        System.out.println("========================================");
    }

    public int generateSecretNumber() {
        return random.nextInt(MAX - MIN + 1) + MIN;
    }


    public int getUserGuess() {
        int guess;

        while (true) {
            System.out.print("Enter your guess (1-100): ");
            guess = input.nextInt();

            if (guess < MIN || guess > MAX) {
                System.out.println("Invalid! Please enter a number between 1 and 100.");
            } else {
                return guess;
            }
        }
    }

    // Give hint, crush ko sya eme
    public void giveHint(int guess) {
        if (guess < secretNumber) {
            System.out.println("Too low! Try a higher number.");
        } else if (guess > secretNumber) {
            System.out.println("Too high! Try a lower number.");
        }
    }

    // Play the game not my heart eme
    public void playGame() {
        attempts = 0;

        while (attempts < MAX_ATTEMPTS) {
            attempts++;
            System.out.println("\n--- Attempt #" + attempts + " ---");

            int guess = getUserGuess();

            if (guess == secretNumber) {
                System.out.println("\nCongratulations " + playerName + "!");
                System.out.println("You guessed the number " + secretNumber + " in " + attempts + " attempts!");
                return;
            } else {
                giveHint(guess);
            }
        }

        // If nag failed kayo ay haha eme
        System.out.println("\nGAME OVER!");
        System.out.println("You've used all " + MAX_ATTEMPTS + " attempts.");
        System.out.println("The secret number was " + secretNumber + ".");
        System.out.println("Better luck next time, " + playerName + "!");
    }


    public void displayStats() {
        String rating;

        if (attempts == 1) {
            rating = "Perfect!";
        } else if (attempts <= 3) {
            rating = "Excellent!";
        } else if (attempts <= 6) {
            rating = "Good job!";
        } else if (attempts <= 10) {
            rating = "Nice try!";
        } else {
            rating = "Better luck next time!";
        }

        System.out.println("\n========================================");
        System.out.println("            GAME STATISTICS");
        System.out.println("========================================");
        System.out.println("Player: " + playerName);
        System.out.println("Secret Number: " + secretNumber);
        System.out.println("Attempts Used: " + attempts);
        System.out.println("Rating: " + rating);
        System.out.println("========================================");
    }

 
    public boolean askPlayAgain() {
        System.out.print("\nWould you like to play again, " + playerName + "? (Y/N): ");
        String choice = input.next();

        return choice.equalsIgnoreCase("Y");
    }

 
    public void startGame() {
        System.out.println("========================================");
        System.out.println("    WELCOME TO THE GUESSING GAME!");
        System.out.println("========================================");

        System.out.print("Enter your name: ");
        playerName = input.nextLine();

        do {
            secretNumber = generateSecretNumber();
            displayWelcome();
            playGame();
            displayStats();
        } while (askPlayAgain());

        System.out.println("\n========================================");
        System.out.println("Thanks for playing, " + playerName + "!");
        System.out.println("See you next time!");
        System.out.println("========================================");
    }

    // Main method
    public static void main(String[] args) {
        GuessingGame game = new GuessingGame();
        game.startGame();
    }
}