package Task1;
import java.util.Scanner;
import java.util.Random;
public class Numguessinggame {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random random = new Random();
        String playAgain;
        System.out.println("===========================");
        System.out.println("    NUMBER GUESSING GAME   ");
        System.out.println("===========================");
        do {
            int secretnumber = random.nextInt(100) + 1;
            int attempts = 0;
            int guess = 0;
            System.out.println(" Welcome to number guessing game ! ");
            System.out.println(" \nHere I have selected a number between 1 to 100 .");
            System.out.println(" Try making a guess . You will get hints while doing it");
            while (true) {
                System.out.println("\nEnter your guess: ");
                if (in.hasNextInt()) {
                    guess = in.nextInt();
                    in.nextLine();

                    if (guess < 1 || guess > 100) {
                        System.out.println("Please enter a number between 1 and 100");
                        continue;
                    }

                    attempts++;
                    if (guess > secretnumber) {
                        System.out.println(" Too high ! Try a smaller number .");
                    } else if (guess < secretnumber) {
                        System.out.println(" Too low ! Try a bigger number . ");
                    } else {
                        System.out.println("\nCongratulations You guessed it correctly !! Hooray ... ");
                        System.out.println("The secret number was: " + secretnumber);
                        System.out.println("Total attempts: " + attempts);
                        break;
                    }
                } else {
                    System.out.println(" Invalid input ! only numbers are accepted that too between 1 - 100");
                    in.nextLine();
                }
            }
            while (true) {
                System.out.print("\nDo you want to play again? (yes/no): ");
                playAgain = in.nextLine().trim();
                if (playAgain.equalsIgnoreCase("yes")
                        || playAgain.equalsIgnoreCase("no")) {
                    break;
                }
                System.out.println("Please enter yes or no.");
            }
        }
        while (playAgain.equalsIgnoreCase("yes"));
        System.out.println("\nThank you for giving your time! ");
        System.out.println(" I hope you enjoyed it .");
        System.out.println(" Have a good day !");
        in.close();
    }
}
