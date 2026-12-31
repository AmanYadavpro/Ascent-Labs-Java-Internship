
package Task1;

import java.util.Scanner;
import java.util.Random;

public class Numguessinggame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int number = random.nextInt(100) + 1;
        int attempts = 0;
        int guess;

        System.out.println("NUMBER GUESSING GAME");
        System.out.println("Guess a number between 1 and 100.");

        while (true) {

            System.out.print("Enter your guess: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
                continue;
            }

            guess = sc.nextInt();

            if (guess < 1 || guess > 100) {
                System.out.println("Enter a number between 1 and 100.");
                continue;
            }

            attempts++;

            if (guess > number) {
                System.out.println("Your guess is too high.");
            }
            else if (guess < number) {
                System.out.println("Your guess is too low.");
            }
            else {
                System.out.println("Correct! You guessed the number.");
                System.out.println("Number of attempts: " + attempts);
                break;
            }
        }

        sc.close();
    }
}
