package Task5;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
public class ReportCardGenerator {
    public static String calculateGrade(double percentage)
    {
        if (percentage >= 90)
        {
            return "A+";
        }
        else if (percentage >= 80)
        {
            return "A";
        }
        else if (percentage >= 70)
        {
            return "B";
        }
        else if (percentage >= 60)
        {
            return "C";
        }
        else if (percentage >= 40)
        {
            return "D";
        } else
        {
            return "F";
        }
    }
    public static void main(String[] args)
    {
        File inputFile = new File("students.txt");
        if (!inputFile.exists())
        {
            System.out.println("Error: students.txt file not found!");
            System.out.println("Please create students.txt in the project root folder.");
            return;
        }
        int validStudents = 0;
        int invalidRecords = 0;
        try (Scanner fileScanner = new Scanner(inputFile);
             PrintWriter writer = new PrintWriter("report.txt"))
        {
            writer.println("==========================================");
            writer.println("             STUDENT REPORT CARD");
            writer.println("==========================================");
            System.out.println("Reading student records...\n");
            while (fileScanner.hasNextLine())
            {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty())
                {
                    continue;
                }

                String[] data = line.split(",", -1);
                if (data.length < 3 || (data.length - 1) % 2 != 0)
                {
                    System.out.println("Invalid record skipped: " + line);
                    invalidRecords++;
                    continue;
                }
                String studentName = data[0].trim();
                if (studentName.isEmpty())
                {
                    System.out.println("Invalid record: Student name is missing.");
                    invalidRecords++;
                    continue;
                }
                ArrayList<String> subjects = new ArrayList<>();
                ArrayList<Integer> marks = new ArrayList<>();
                int totalMarks = 0;
                boolean validRecord = true;
                for (int i = 1; i < data.length; i += 2)
                {
                    String subject = data[i].trim();
                    String markText = data[i + 1].trim();
                    if (subject.isEmpty())
                    {
                        validRecord = false;
                        break;
                    }
                    try
                    {
                        int mark = Integer.parseInt(markText);
                        if (mark < 0 || mark > 100)
                        {
                            validRecord = false;
                            break;
                        }
                        subjects.add(subject);
                        marks.add(mark);
                        totalMarks += mark;
                    }
                    catch (NumberFormatException e)
                    {
                        validRecord = false;
                        break;
                    }
                }
                if (!validRecord || subjects.isEmpty())
                {
                    System.out.println("Invalid marks or subject in record: " + line);
                    invalidRecords++;
                    continue;
                }
                double percentage = (double) totalMarks / marks.size();
                String grade = calculateGrade(percentage);
                System.out.println("Student: " + studentName);
                writer.println("\nStudent: " + studentName);
                for (int i = 0; i < subjects.size(); i++)
                {
                    System.out.println(
                            subjects.get(i) + ": " + marks.get(i) + "/100"
                    );
                    writer.println(
                            subjects.get(i) + ": " + marks.get(i) + "/100"
                    );
                }
                System.out.printf("Total Marks: %d/%d%n",
                        totalMarks, marks.size() * 100);
                System.out.printf("Percentage: %.2f%%%n", percentage);
                System.out.println("Grade: " + grade);
                System.out.println("------------------------------------------");
                writer.println("Total Marks: " + totalMarks + "/" + (marks.size() * 100));
                writer.printf("Percentage: %.2f%%%n", percentage);
                writer.println("Grade: " + grade);
                writer.println("------------------------------------------");
                validStudents++;
            }
            writer.println("\n==========================================");
            writer.println("Total valid students: " + validStudents);
            writer.println("Invalid records skipped: " + invalidRecords);
            writer.println("==========================================");
            System.out.println("\nReport generated successfully!");
            System.out.println("Valid students: " + validStudents);
            System.out.println("Invalid records: " + invalidRecords);
            System.out.println("Check report.txt for the complete report.");
        } catch (FileNotFoundException e) {
            System.out.println("Error: Unable to open the input or output file.");
        }
    }
}
