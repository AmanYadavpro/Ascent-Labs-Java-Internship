package Task2;
import java.util.Scanner;
class TextToolkit {

    public static int countCharacters(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (Character.isLetterOrDigit(text.charAt(i))) {
                count++;
            }
        }
        return count;
    }
    public static int countWords(String text) {
        if (text.trim().isEmpty()) {
            return 0;
        }
        String[] words = text.trim().split("\\s+");
        return words.length;
    }
    public static String findLongestWord(String text) {
        String[] words = text.trim().split("\\s+");
        String longest = "";
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        int choice;
        do {
            System.out.println("\n--- TEXT TOOLKIT ---");
            System.out.println("1. Count characters");
            System.out.println("2. Count words");
            System.out.println("3. Find longest word");
            System.out.println("4. Convert to uppercase");
            System.out.println("5. Convert to lowercase");
            System.out.println("6. Reverse text");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Characters: " + countCharacters(sentence));
                    break;
                case 2:
                    System.out.println("Words: " + countWords(sentence));
                    break;
                case 3:
                    System.out.println("Longest word: " + findLongestWord(sentence));
                    break;
                case 4:
                    System.out.println("Uppercase: " + sentence.toUpperCase());
                    break;
                case 5:
                    System.out.println("Lowercase: " + sentence.toLowerCase());
                    break;
                case 6:
                    String reversed = new StringBuilder(sentence).reverse().toString();
                    System.out.println("Reversed text: " + reversed);
                    break;
                case 7:
                    System.out.println("Program closed.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 7);
        sc.close();
    }
}
