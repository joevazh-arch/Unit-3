 import java.util.Scanner;
public class Grade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your current grade percentage: ");
        int currentGrade = scanner.nextInt();
        System.out.print("Enter your final exam weight (as a percentage): ");
        int finalExamWeight = scanner.nextInt();
        System.out.print("Enter your desired letter grade (A, B, C, D, F): ");
        String desiredGrade = scanner.next();
        int grade = 0;

        switch (desiredGrade.toUpperCase()) {
            case "A":
                grade = 90;
                break;
            case "B":
                grade = 80;
                break;
            case "C":
                grade = 70;
                break;
            case "D":
                grade = 60;
                break;
            case "F":
                grade = 0;
                break;
            default:
                System.out.println("Invalid grade.");
                break;
        }

        int finalExamScore = currentGrade + 100 * (grade - currentGrade) / finalExamWeight;
        System.out.println("You need to score at least " + finalExamScore + " on the final exam.");
        scanner.close();
    }
}
