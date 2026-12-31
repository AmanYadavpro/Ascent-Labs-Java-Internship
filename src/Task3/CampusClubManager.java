package Task3;
import java.util.ArrayList;
import java.util.Scanner;

abstract class Member {
    String name;
    int id;

    Member(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract void showRole();

    void display() {
        System.out.println("\nName: " + name);
        System.out.println("ID: " + id);
        showRole();
    }
}

class President extends Member {

    President(String name, int id) {
        super(name, id);
    }

    @Override
    void showRole() {
        System.out.println("Role: President");
        System.out.println("Duty: Leads the club.");
    }
}

class Treasurer extends Member {
    double budget;

    Treasurer(String name, int id, double budget) {
        super(name, id);
        this.budget = budget;
    }

    @Override
    void showRole() {
        System.out.println("Role: Treasurer");
        System.out.println("Duty: Manages club money.");
        System.out.println("Club Budget: Rs. " + budget);
    }
}

class Volunteer extends Member {

    Volunteer(String name, int id) {
        super(name, id);
    }

    @Override
    void showRole() {
        System.out.println("Role: Volunteer");
        System.out.println("Duty: Helps in club activities.");
    }
}

public class CampusClubManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Member> members = new ArrayList<>();

        System.out.print("Enter number of members: ");
        int total = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < total; i++) {

            System.out.print("\nEnter member name: ");
            String name = sc.nextLine();

            System.out.println("Choose role:");
            System.out.println("1. President");
            System.out.println("2. Treasurer");
            System.out.println("3. Volunteer");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            int id = 101 + i;

            if (choice == 1) {
                members.add(new President(name, id));
            }
            else if (choice == 2) {
                System.out.print("Enter club budget: ");
                double budget = sc.nextDouble();
                sc.nextLine();

                members.add(new Treasurer(name, id, budget));
            }
            else if (choice == 3) {
                members.add(new Volunteer(name, id));
            }
            else {
                System.out.println("Invalid role. Member not added.");
            }
        }

        System.out.println("\n--- CLUB MEMBER DETAILS ---");

        for (Member member : members) {
            member.display();
        }

        System.out.println("\nTotal registered members: " + members.size());

        sc.close();
    }
}
