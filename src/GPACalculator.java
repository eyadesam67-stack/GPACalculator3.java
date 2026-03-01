import java.util.Scanner;

public class GPACalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int subjects = input.nextInt();
        input.nextLine();

        double totalPoints = 0;
        int totalCredits = 0;

        for (int i = 1; i <= subjects; i++) {

            System.out.println("\nSubject " + i);

            System.out.print("Enter grade (A+, A, A-, B+, B, B-, C+, C, C-, D+, D, D-, F): ");
            String grade = input.nextLine().toUpperCase();

            System.out.print("Enter credit hours: ");
            int credit = input.nextInt();
            input.nextLine();

            double gradePoint = 0;

            switch (grade) {

                case "A+":
                    gradePoint = 4.0;
                case "A":
                    gradePoint = 3.7;
                    break;

                case "A-":
                    gradePoint = 3.4;
                    break;

                case "B+":
                    gradePoint = 3.2;
                    break;

                case "B":
                    gradePoint = 3.0;
                    break;

                case "B-":
                    gradePoint = 2.8;
                    break;

                case "C+":
                    gradePoint = 2.6;
                    break;

                case "C":
                    gradePoint = 2.4;
                    break;

                case "C-":
                    gradePoint = 2.2;
                    break;

                case "D+":
                    gradePoint = 2.0;
                    break;

                case "D":
                    gradePoint = 1.5;
                    break;

                case "D-":
                    gradePoint = 1.0;
                    break;

                case "F":
                    gradePoint = 0.0;
                    break;

                default:
                    System.out.println("Invalid grade! Counted as 0.");
                    gradePoint = 0.0;
            }

            totalPoints += gradePoint * credit;
            totalCredits += credit;
        }

        if (totalCredits == 0) {
            System.out.println("\nNo credit hours entered.");
        } else {
            double gpa = totalPoints / totalCredits;
            System.out.printf("\nYour GPA is: %.2f\n", gpa);
        }

        input.close();
    }
}