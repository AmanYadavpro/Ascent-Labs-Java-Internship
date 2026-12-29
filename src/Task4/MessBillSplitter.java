package Task4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
class Expense
{
    String paidBy;
    long amountInPaise;
    String description;
    public Expense(String paidBy, long amountInPaise, String description)
    {
        this.paidBy = paidBy;
        this.amountInPaise = amountInPaise;
        this.description = description;
    }
}
public class MessBillSplitter
{
    public static int readPositiveInt(Scanner in, String message)
    {
        int number;
        while (true)
        {
            System.out.print(message);
            if (in.hasNextInt())
            {
                number = in.nextInt();
                in.nextLine();

                if (number > 0)
                {
                    return number;
                }
            }
            else
            {
                in.nextLine();
            }
            System.out.println("Please enter a valid positive number.");
        }
    }
    public static long readAmountInPaise(Scanner in)
    {
        while (true)
        {
            System.out.print("Enter amount in rupees: ");
            if (in.hasNextDouble())
            {
                double amount = in.nextDouble();
                in.nextLine();
                if (Double.isFinite(amount) && amount > 0)
                {
                    return Math.round(amount * 100);
                }
            }
            else
            {
                in.nextLine();
            }
            System.out.println("Please enter a valid amount greater than zero.");
        }
    }
    public static String formatMoney(long amountInPaise)
    {
        return String.format("Rs. %.2f", amountInPaise / 100.0);
    }
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        ArrayList<String> members = new ArrayList<>();
        ArrayList<Expense> expenses = new ArrayList<>();
        HashMap<String, Long> balances = new HashMap<>();
        System.out.println("==================================");
        System.out.println("         MESS BILL SPLITTER");
        System.out.println("==================================");
        int numberOfMembers = readPositiveInt(
                in, "\nEnter number of members sharing the bill: ");
        for (int i = 0; i < numberOfMembers; i++)
        {
            System.out.print("Enter name of member " + (i + 1) + ": ");
            String name = in.nextLine().trim();
            while (name.isEmpty() || members.contains(name))
            {
                if (name.isEmpty())
                {
                    System.out.print("Name cannot be empty. Enter again: ");
                } else
                {
                    System.out.print("This name is already entered. Enter a different name: ");
                }
                name = in.nextLine().trim();
            }
            members.add(name);
            balances.put(name, 0L);
        }
        System.out.println("\n---------- ENTER EXPENSES ----------");
        int numberOfExpenses = readPositiveInt(
                in, "How many expenses do you want to record? ");
        for (int i = 0; i < numberOfExpenses; i++)
        {
            System.out.println("\nExpense " + (i + 1));
            System.out.println("Members: " + members);
            System.out.print("Who paid? Enter member name: ");
            String paidBy = in.nextLine().trim();
            while (!members.contains(paidBy))
            {
                System.out.print("Member not found. Enter a registered name: ");
                paidBy = in.nextLine().trim();
            }
            long amount = readAmountInPaise(in);
            System.out.print("What was this expense for? ");
            String description = in.nextLine().trim();
            while (description.isEmpty())
            {
                System.out.print("Description cannot be empty. Enter again: ");
                description = in.nextLine().trim();
            }
            Expense expense = new Expense(paidBy, amount, description);
            expenses.add(expense);
            System.out.println("Expense recorded successfully!");
        }
        System.out.println("\n========== EXPENSE SUMMARY ==========");
        long totalExpense = 0;
        for (Expense expense : expenses)
        {
            System.out.println(
                    expense.paidBy + " paid " +
                            formatMoney(expense.amountInPaise) +
                            " for " + expense.description
            );
            totalExpense += expense.amountInPaise;
            long previousAmount = balances.get(expense.paidBy);
            balances.put( expense.paidBy,previousAmount + expense.amountInPaise);
        }
        System.out.println("-------------------------------------");
        System.out.println("Total expense: " + formatMoney(totalExpense));
        long equalShare = totalExpense / numberOfMembers;
        long remainingPaise = totalExpense % numberOfMembers;
        System.out.println("\n========== MEMBER BALANCES ==========");
        for (int i = 0; i < members.size(); i++)
        {
            String member = members.get(i);
            long memberShare = equalShare;
            if (i < remainingPaise)
            {
                memberShare++;
            }
            long paid = balances.get(member);
            long balance = paid - memberShare;
            balances.put(member, balance);
            System.out.println("\nMember: " + member);
            System.out.println("Paid: " + formatMoney(paid));
            System.out.println("Share: " + formatMoney(memberShare));
            if (balance > 0)
            {
                System.out.println("Should receive: " + formatMoney(balance));
            } else if (balance < 0)
            {
                System.out.println("Needs to pay: " + formatMoney(-balance));
            }
            else
            {
                System.out.println("All settled!");
            }
        }
        System.out.println("\n========== SETTLEMENT ==========");
        ArrayList<String> debtors = new ArrayList<>();
        ArrayList<String> creditors = new ArrayList<>();
        for (String member : members)
        {
            long balance = balances.get(member);
            if (balance < 0)
            {
                debtors.add(member);
            }
            else if (balance > 0)
            {
                creditors.add(member);
            }
        }
        int debtorIndex = 0;
        int creditorIndex = 0;
        while (debtorIndex < debtors.size()
                && creditorIndex < creditors.size())
        {
            String debtor = debtors.get(debtorIndex);
            String creditor = creditors.get(creditorIndex);

            long amountToPay = Math.min(
                    -balances.get(debtor),
                    balances.get(creditor)
            );
            System.out.println(
                    debtor + " pays " + creditor +
                            " : " + formatMoney(amountToPay)
            );
            balances.put(debtor, balances.get(debtor) + amountToPay);
            balances.put(creditor, balances.get(creditor) - amountToPay);
            if (balances.get(debtor) == 0)
            {
                debtorIndex++;
            }
            if (balances.get(creditor) == 0)
            {
                creditorIndex++;
            }
        }
        if (debtors.isEmpty() && creditors.isEmpty()) {
            System.out.println("Everyone has already paid their equal share!");
        }
        System.out.println("\nMess bill calculation completed!");
        in.close();
    }
}
