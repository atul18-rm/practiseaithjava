 import java.util.Scanner;

public class NestedIfElse {
    public static void main(String[] args) {

        int passingMarks = 40;
        int obtainedMarks;
        char grade;

        Scanner in = new Scanner(System.in);

        System.out.print("Enter your obtained marks: ");
        obtainedMarks = in.nextInt();

        if (obtainedMarks >= passingMarks) {
            if (obtainedMarks > 90) {
                grade = 'A';
            } else if (obtainedMarks >= 75) {
                grade = 'B';
            } else if (obtainedMarks >= 60) {
                grade = 'C';
            } else {
                grade = 'D';
            }

            System.out.println("YOU PASSED THE EXAM SUCCESSFULLY! GREAT FUTURE!");
            System.out.println("Your Grade: " + grade);

        } else {
            grade = 'F';
            System.out.println("SORRY! AWFUL NEWS FOR YOU, UNFORTUNATELY YOU FAILED!");
            System.out.println("Your Grade: " + grade);
        }

        in.close();
    }
}
