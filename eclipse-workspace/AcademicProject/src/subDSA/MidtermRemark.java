package subDSA;

import java.util.Scanner;

public class MidtermRemark {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input student's name
        System.out.print("Student Name: ");
        String name = scanner.nextLine();

        // Input quiz scores
        double totalQuizScore = 0;
        for (int i = 1; i <= 4; i++) {
            System.out.print("Quiz " + i + " Score: ");
            double quizScore = scanner.nextDouble();
            totalQuizScore += quizScore;}

        // Input midterm exam score
        System.out.print("Midterm Exam Score: ");
        double midtermScore = scanner.nextDouble();

        // Calculate the midterm grade
        double averageQuizScore = totalQuizScore / 4;
        double midtermGrade = 0.6 * averageQuizScore + 0.4 * midtermScore;

        // Determine the remark
        String remark = (midtermGrade < 75) ? "Failed" : "Passed";
        remark = (midtermGrade >= 0 && midtermGrade <= 100) ? remark : "Unknown";


        
        System.out.println();
        
        // Display the results
        System.out.println("Student Name: " + name);
        System.out.println("Midterm Grade: " + midtermGrade);
        System.out.println("Remark: " + remark);

        scanner.close();
    }
}