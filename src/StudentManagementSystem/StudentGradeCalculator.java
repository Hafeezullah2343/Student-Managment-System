package StudentManagementSystem;

public class StudentGradeCalculator {

    public static String calculateGrade(int marks) {

        if (marks >= 90) {
            return "A";
        }
        else if (marks >= 80) {
            return "B";
        }
        else if (marks >= 70) {
            return "C";
        }
        else if (marks >= 50) {
            return "D";
        }
        else {
            return "F";
        }
    }
}