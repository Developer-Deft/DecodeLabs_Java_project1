import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;

public class DecodeLabs_Java_p1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        char playAgain;
        int totalScore = 0;

        do {

            int randomNumber = random.nextInt(100) + 1;
            int attempts = 0;
            int score = 100;
            boolean guessedCorrectly = false;

            System.out.println("\n=====================================");
            System.out.println("      NUMBER GUESSING GAME");
            System.out.println("=====================================");
            System.out.println("I have generated a number between 1 and 100.");
            System.out.println("Try to guess the number!");

            while (!guessedCorrectly) {

                try {

                    System.out.print("\nEnter your guess: ");
                    int guess = sc.nextInt();

                    attempts++;

                    if (guess > randomNumber) {
                        System.out.println("Too High!");
                        score -= 10;
                    }
                    else if (guess < randomNumber) {
                        System.out.println("Too Low!");
                        score -= 10;
                    }
                    else {
                        guessedCorrectly = true;

                        if (score < 10) {
                            score = 10;
                        }

                        totalScore += score;

                        System.out.println("\nCongratulations!");
                        System.out.println("You guessed the correct number.");

                        System.out.println("Correct Number : " + randomNumber);
                        System.out.println("Attempts       : " + attempts);
                        System.out.println("Round Score    : " + score);
                        System.out.println("Total Score    : " + totalScore);
                    }

                }
                catch (InputMismatchException e) {

                    System.out.println("Invalid Input!");
                    System.out.println("Please enter numbers only.");

                    sc.next(); // Clear invalid input
                }

            }

            System.out.print("\nDo you want to play again? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("\n=====================================");
        System.out.println("Thank You For Playing!");
        System.out.println("Your Final Score : " + totalScore);
        System.out.println("=====================================");

        sc.close();
    }
}