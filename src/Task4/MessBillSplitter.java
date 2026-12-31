
package Task4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Expense {
    String payer;
    String description;
    double amount;

    Expense(String payer, String description, double amount) {
        this.payer = payer;
        this.description = description;
        this.amount = amount;
    }
}

public class MessBillSplitter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> members = new ArrayList<>();
        ArrayList<Expense> expenses = new ArrayList<>();
        HashMap<String, Double> balances = new HashMap<>();

        System.out.print("Enter number of members: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0) {
            System.out.println("Number of members must be greater than zero.");
            sc.close();
            return;
        }

        // Add members
        for (int i = 0; i < n; i++) {

            System.out.print("Enter member name: ");
            String name = sc.nextLine();

            members.add(name);
            balances.put(name, 0.0);
        }

        System.out.print("\nEnter number of expenses: ");
        int totalExpenses = sc.nextInt();
        sc.nextLine();

        double total = 0;

        // Record expenses
        for (int i = 0; i < totalExpenses; i++) {

            System.out.print("\nWho paid? ");
            String payer = sc.nextLine();

            System.out.print("Enter expense description: ");
            String description = sc.nextLine();

            System.out.print("Enter amount: Rs. ");
            double amount = sc.nextDouble();
            sc.nextLine();

            if (!balances.containsKey(payer) || amount <= 0) {
                System.out.println("Invalid member or amount. Expense ignored.");
                continue;
            }

            Expense expense = new Expense(payer, description, amount);
            expenses.add(expense);

            double oldAmount = balances.get(payer);
            balances.put(payer, oldAmount + amount);

            total += amount;

            System.out.println("Expense added successfully.");
        }

        // Display recorded expenses
        System.out.println("\n--- EXPENSE DETAILS ---");

        for (Expense expense : expenses) {
            System.out.println(expense.payer + " paid Rs. "
                    + expense.amount + " for " + expense.description);
        }

        // Calculate equal share
        double share = total / n;

        for (String name : members) {
            double paid = balances.get(name);
            balances.put(name, paid - share);
        }

        System.out.println("\nTotal expense: Rs. " + total);
        System.out.println("Each member's share: Rs. " + share);

        // Separate members who owe and receive money
        ArrayList<String> debtors = new ArrayList<>();
        ArrayList<String> creditors = new ArrayList<>();

        for (String name : members) {

            double balance = balances.get(name);

            if (balance < -0.01) {
                debtors.add(name);
            } else if (balance > 0.01) {
                creditors.add(name);
            }
        }

        // Calculate who pays whom
        System.out.println("\n--- SETTLEMENT DETAILS ---");

        int i = 0;
        int j = 0;

        while (i < debtors.size() && j < creditors.size()) {

            String debtor = debtors.get(i);
            String creditor = creditors.get(j);

            double amountOwed = -balances.get(debtor);
            double amountToReceive = balances.get(creditor);

            double payment = Math.min(amountOwed, amountToReceive);

            System.out.println(debtor + " pays Rs. " + payment
                    + " to " + creditor);

            balances.put(debtor, balances.get(debtor) + payment);
            balances.put(creditor, balances.get(creditor) - payment);

            if (Math.abs(balances.get(debtor)) < 0.01) {
                i++;
            }

            if (Math.abs(balances.get(creditor)) < 0.01) {
                j++;
            }
        }

        sc.close();
    }
}
