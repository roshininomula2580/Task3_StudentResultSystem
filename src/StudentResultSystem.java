import java.util.Scanner;

public class StudentResultSystem {

    public static String calculateGrade(double percentage) {
        if (percentage >= 90) return "A+";
        else if (percentage >= 80) return "A";
        else if (percentage >= 70) return "B";
        else if (percentage >= 60) return "C";
        else if (percentage >= 50) return "D";
        else return "Fail";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char choice;

        do {
            System.out.println("\nEnter Student Name:");
            String name = sc.nextLine();

            int totalMarks = 0;
            int subjects = 3;

            for (int i = 1; i <= subjects; i++) {
                System.out.println("Enter marks for Subject " + i + " (0-100):");
                int marks = sc.nextInt();

                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid marks. Try again.");
                    i--;
                    continue;
                }

                totalMarks += marks;
            }

            sc.nextLine(); // clear input buffer

            double percentage = totalMarks / (double) subjects;
            String grade = calculateGrade(percentage);

            System.out.println("\n----- RESULT -----");
            System.out.println("Name: " + name);
            System.out.println("Total Marks: " + totalMarks);
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Grade: " + grade);

            System.out.println("\nEnter another student? (y/n)");
            choice = sc.nextLine().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        sc.close();
        System.out.println("Program Ended.");
    }
}