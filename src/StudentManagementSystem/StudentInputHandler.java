package StudentManagementSystem;

import java.util.Scanner;

public class StudentInputHandler {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = StudentManager.getInstance();
        StudentOutputHandler output = new StudentOutputHandler();

        System.out.print("Enter number of student to add..:");
        int numberOfStudents = sc.nextInt();
        manager.setCapacity(numberOfStudents);

        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Update Student");
            System.out.println("4. Search Student");
            System.out.println("5. Display All");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    System.out.print("Enter Attendance: ");
                    int attendance = sc.nextInt();

                    System.out.print("Enter Grade: ");
                    char grade = sc.next().charAt(0);

                    Student s = new Student(id, name, marks, attendance);
                    manager.addStudent(s);
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int removeId = sc.nextInt();
                    manager.removeStudent(removeId);
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter new Name: ");
                    String updateName = sc.next();

                    System.out.print("Enter new Marks: ");
                    int updateMarks = sc.nextInt();

                    System.out.print("Enter new Attendance: ");
                    int updateAttendance = sc.nextInt();

                    Student student = new Student(updateId, updateName, updateMarks, updateAttendance);
                    manager.updateStudent(updateId , student);
                    break;

                case 4:
                    System.out.print("Enter ID to search student:");
                    int searchId = sc.nextInt();
                    Student found = manager.searchStudent(searchId);
                    if (found != null) {
                        output.displayStudent(found);
                    }else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 5:
                    Student[] students = manager.getStudents();
                    output.printAllStudent(students);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
