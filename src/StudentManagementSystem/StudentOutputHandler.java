package StudentManagementSystem;

public class StudentOutputHandler {

    public void displayStudent(Student student) {
        System.out.println("ID:" + student.getStdId() +
                ", Name:" + student.getStdName() +
                ", Mark:" + student.getStdMark() +
                ", Attendance:" + student.getStdAttendance() +
                ", Grade:" + student.getGrade());
    }


    public void printAllStudent(Student[] students) {

        if (students == null) {
            System.out.println("No students available.");
            return;
        }

        for (Student s : students) {
            if (s != null) {
                displayStudent(s);
            }
        }
    }
}
