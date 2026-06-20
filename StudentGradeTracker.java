//CODEALPHA INTERNSHIP TASK1
import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] name = new String[n];
        int[] marks = new int[n];

        int total = 0;
        int highest = 0;
        int lowest = 100;

        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Name: ");
            name[i] = sc.nextLine();

            System.out.print("Enter Marks: ");
            marks[i] = sc.nextInt();
            sc.nextLine();

            total += marks[i];

            if (marks[i] > highest)
                highest = marks[i];

            if (marks[i] < lowest)
                lowest = marks[i];
        }

        double average = (double) total / n;

        System.out.println("\n========== STUDENT REPORT ==========");

        for (int i = 0; i < n; i++) {

            String grade;
            String result;

            if (marks[i] >= 90)
                grade = "A+";
            else if (marks[i] >= 75)
                grade = "A";
            else if (marks[i] >= 60)
                grade = "B";
            else if (marks[i] >= 40)
                grade = "C";
            else
                grade = "F";

            if (marks[i] >= 40)
                result = "PASS";
            else
                result = "FAIL";

            System.out.println(
                "Name : " + name[i] +
                " | Marks : " + marks[i] +
                " | Grade : " + grade +
                " | Result : " + result
            );
        }

        System.out.println("\n========== SUMMARY ==========");
        System.out.println("Average Marks : " + average);
        System.out.println("Highest Marks : " + highest);
        System.out.println("Lowest Marks  : " + lowest);

        sc.close();
    }
}