
package Task5;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class ReportCardGenerator {

    public static void main(String[] args) {

        try {
            File file = new File("students.txt");

            Scanner sc = new Scanner(file);
            PrintWriter writer = new PrintWriter("report.txt");

            while (sc.hasNextLine()) {

                String line = sc.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                if (data.length < 2 || data[0].trim().isEmpty()) {
                    System.out.println("Invalid student record skipped.");
                    continue;
                }

                try {
                    String name = data[0].trim();

                    int total = 0;
                    int subjects = 0;

                    for (int i = 1; i < data.length; i++) {

                        int marks = Integer.parseInt(data[i].trim());

                        if (marks < 0 || marks > 100) {
                            throw new NumberFormatException();
                        }

                        total += marks;
                        subjects++;
                    }

                    double percentage = (double) total / subjects;

                    String grade;

                    if (percentage >= 90) {
                        grade = "A";
                    } else if (percentage >= 75) {
                        grade = "B";
                    } else if (percentage >= 60) {
                        grade = "C";
                    } else if (percentage >= 40) {
                        grade = "D";
                    } else {
                        grade = "F";
                    }

                    String result = "Student: " + name
                            + "\nTotal Marks: " + total
                            + "\nPercentage: " + percentage + "%"
                            + "\nGrade: " + grade
                            + "\n----------------------";

                    System.out.println(result);
                    writer.println(result);

                } catch (NumberFormatException e) {
                    System.out.println("Invalid marks for a student. Record skipped.");
                }
            }

            sc.close();
            writer.close();

            System.out.println("Report generated successfully.");

        } catch (FileNotFoundException e) {
            System.out.println("students.txt file not found.");
        }
    }
}
