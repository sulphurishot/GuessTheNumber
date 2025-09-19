import java.util.Random;
import java.util.Scanner;

class Game {
    private int computerGuessedNumber;
    private int n;

    public void generateRandomNumber() {
        Random random = new Random();
        computerGuessedNumber = random.nextInt(101); // 0 to 100
    }

    public void takeUserInput(Scanner scanner) {
        System.out.print("Enter a number between 0 to 100: ");
        n = scanner.nextInt();
    }

    public boolean isCorrectNumber() {
        if (n == computerGuessedNumber) {
            return true;
        } else if (n < 0 || n > 100) {
            System.out.println("Wrong choice of number.");
        } else if (n > computerGuessedNumber) {
            System.out.println("Guessed number is greater than the number computer guessed. Try again!");
        } else {
            System.out.println("Guessed number is less than the number computer guessed.");
        }
        return false;
    }
}

public class GuessTheNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Game game = new Game();
        int score = 0;
        boolean keepPlaying = true;

        while (keepPlaying) {
            game.generateRandomNumber();

            boolean gussedCorrectly = false;
            while (!gussedCorrectly) {
                game.takeUserInput(scanner);
                gussedCorrectly = game.isCorrectNumber();
                if (gussedCorrectly) {
                    System.out.println("Yay! You guessed correct.");
                }
                score++;
            }
            System.out.println("Your current score : " + score);
            System.out.print("Do you want to play again? (yes/no): ");
            String response = scanner.next().trim().toLowerCase();
            keepPlaying = response.equals("yes") || response.equals("y");
        }
        System.out.println("Thanks for playing! Final score: " + score);
        scanner.close();
    }
}