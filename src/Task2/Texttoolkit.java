package Task2;

import java.util.Scanner;
public class Texttoolkit {

    public static void characterscount(String sentence) {
        int count = 0;
        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                count++;
            }
        }
        System.out.println("Total characters: " + count);
    }
    public static void wordscount(String sentence) {
        String[] words = sentence.trim().split("\\s+");
        int count = 0;
        for (String word : words) {
            word = word.replaceAll("[^a-zA-Z0-9]", "");
            if (!word.isEmpty()) {
                count++;
            }
        }
        System.out.println("Total words: " + count);
    }
    public static void findlongestword(String sentence)
    {
        String[] words = sentence.split("\\s+");
        String longestWord = "";
        for (String word : words) {
            word = word.replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "");
            if (word.length() > longestWord.length()) {
                longestWord = word;
            }
        }
        if (longestWord.isEmpty()) {
            System.out.println("No valid word found.");
        } else {
            System.out.println("Longest word: " + longestWord);
            System.out.println("Length: " + longestWord.length());
        }
    }
    public static void convertToUppercase(String sentence)
    {
        System.out.println(" Uppercase : " + sentence.toUpperCase());
    }
    public static void convertToLowercase(String sentence)
    {
        System.out.println(" Lowercase : " + sentence.toLowerCase());
    }
    public static void reverseSentence(String sentence)
    {
        String reverse = new StringBuilder(sentence).reverse().toString();
        System.out.println(" Reverse sentence : " + reverse);
    }

    public static void main(String [] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("================================");
        System.out.println("          TEXT TOOLKIT");
        System.out.println("================================");

        System.out.print("Enter a sentence: ");
        String sentence = in.nextLine();

        int choice;
        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Count Characters");
            System.out.println("2. Count Words");
            System.out.println("3. Find Longest Word");
            System.out.println("4. Convert to Uppercase");
            System.out.println("5. Convert to Lowercase");
            System.out.println("6. Reverse Sentence");
            System.out.println("7. Enter New Sentence");
            System.out.println("8. Exit");

            System.out.print("\nEnter your choice: ");
            if (in.hasNextInt()) {
                choice = in.nextInt();
                in.nextLine();
            } else {
                System.out.println("Invalid choice! Enter a number from 1 to 8.");
                in.nextLine();
                choice = 0;
                continue;
            }
            switch (choice) {
                case 1:
                    characterscount(sentence);
                    break;

                case 2:
                    wordscount(sentence);
                    break;

                case 3:
                    findlongestword(sentence);
                    break;

                case 4:
                    convertToUppercase(sentence);
                    break;

                case 5:
                    convertToLowercase(sentence);
                    break;

                case 6:
                    reverseSentence(sentence);
                    break;

                case 7:
                    System.out.println(" Enter a new sentence");
                    sentence = in.nextLine();
                    System.out.println(" Sentence updated successfully");
                    break;

                case 8:
                    System.out.println(" Thank you for using Text toolkit ");
                    break;

                default:
                    System.out.println("Invalid input ! Please enter correct choice between 1-8");
            }
        }
        while (choice != 8) ;
        in.close();
    }
}
