package Task3;
import java.util.ArrayList;
import java.util.Scanner;
abstract class Member
{
    private String name;
    private int memberId;
    public Member(String name, int memberId)
    {
        this.name = name;
        this.memberId = memberId;
    }
    public String getName()
    {
        return name;
    }
    public int getMemberId()
    {
        return memberId;
    }
    public abstract String getRole();
    public abstract void performRole();
    public void displayDetails()
    {
        System.out.println("\nMember ID: " + memberId);
        System.out.println("Name: " + name);
        System.out.println("Role: " + getRole());
        performRole();
    }
}
class President extends Member
{
    public President(String name, int memberId)
    {
        super(name, memberId);
    }
    @Override
    public String getRole()
    {
        return "President";
    }
    @Override
    public void performRole()
    {
        System.out.println("Responsibility: Leads the club and manages activities.");
    }
}
class Treasurer extends Member
{
    private double budget;
    private double expenses;
    public Treasurer(String name, int memberId, double budget, double expenses)
    {
        super(name, memberId);
        this.budget = budget;
        this.expenses = expenses;
    }
    @Override
    public String getRole()
    {
        return "Treasurer";
    }
    @Override
    public void performRole()
    {
        System.out.println("Responsibility: Manages club finances.");
        System.out.println("Total Budget: Rs. " + budget);
        System.out.println("Total Expenses: Rs. " + expenses);
        System.out.println("Remaining Budget: Rs. " + (budget - expenses));
    }
}
class Volunteer extends Member
{
    public Volunteer(String name, int memberId)
    {
        super(name, memberId);
    }
    @Override
    public String getRole()
    {
        return "Volunteer";
    }
    @Override
    public void performRole()
    {
        System.out.println("Responsibility: Helps organize and conduct club events.");
    }
}
public class CampusClubManager
{
    public static double readAmount(Scanner in)
    {
        while (true)
        {
            if (in.hasNextDouble())
            {
                double amount = in.nextDouble();
                in.nextLine();
                if (amount >= 0)
                {
                    return amount;
                }
                System.out.print("Amount cannot be negative. Enter again: ");
            } else
            {
                System.out.print("Invalid input! Enter a valid amount: ");
                in.nextLine();
            }
        }
    }
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        ArrayList<Member> members = new ArrayList<>();
        boolean presidentExists = false;
        System.out.println("==================================");
        System.out.println("       CAMPUS CLUB MANAGER");
        System.out.println("==================================");
        System.out.print("\nEnter number of members: ");
        while (!in.hasNextInt())
        {
            System.out.print("Please enter a valid number: ");
            in.nextLine();
        }
        int numberOfMembers = in.nextInt();
        in.nextLine();
        for (int i = 0; i < numberOfMembers; i++)
        {
            System.out.println("\nEnter details for Member " + (i + 1));
            System.out.print("Enter member name: ");
            String name = in.nextLine();
            int memberId = 101 + i;
            System.out.println("\nSelect Role:");
            System.out.println("1. President");
            System.out.println("2. Treasurer");
            System.out.println("3. Volunteer");
            System.out.print("Enter your choice: ");
            while (!in.hasNextInt())
            {
                System.out.print("Invalid choice! Enter 1, 2 or 3: ");
                in.nextLine();
            }
            int choice = in.nextInt();
            in.nextLine();
            switch (choice)
            {
                case 1:
                    if (!presidentExists)
                    {
                        members.add(new President(name, memberId));
                        presidentExists = true;
                        System.out.println("President added successfully!");
                    } else
                    {
                        System.out.println("A President already exists!");
                        i--;
                    }
                    break;
                case 2:
                    System.out.print("Enter total club budget: Rs. ");
                    double budget = readAmount(in);
                    System.out.print("Enter total expenses: Rs. ");
                    double expenses = readAmount(in);
                    members.add(new Treasurer(name, memberId, budget, expenses));
                    System.out.println("Treasurer added successfully!");
                    break;
                case 3:
                    members.add(new Volunteer(name, memberId));
                    System.out.println("Volunteer added successfully!");
                    break;
                default:
                    System.out.println("Invalid role! Member was not added.");
                    i--;
            }
        }
        System.out.println("\n==================================");
        System.out.println("       REGISTERED MEMBERS");
        System.out.println("==================================");
        for (Member member : members)
        {
            member.displayDetails();
            System.out.println("----------------------------------");
        }
        System.out.println("\nTotal registered members: " + members.size());
        System.out.println("Campus Club Management completed!");
        in.close();
    }
}
