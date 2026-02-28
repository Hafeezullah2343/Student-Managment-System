package StudentManagementSystem;

public class StudentManager {

    private static StudentManager INSTANCE;
    private StudentManager(){}
    public static StudentManager getInstance()
    {
        if(INSTANCE == null)
        {
            INSTANCE = new StudentManager();
        }
        return INSTANCE;
    }


    int count = 0;
   private Student[] students;

    public void setCapacity(int capacity){
        students = new Student[capacity];
    }

    public void addStudent(Student student)
    {
        if (students == null) {
            System.out.println("Capacity not set.");
            return;
        }

        if (count >= students.length){
            System.out.println("Array is full");
            return;
        }

        students[count++] = student;
        System.out.println("Student added successfully");
    }

    public void  removeStudent(int id) {

        if (students == null || count == 0) {
            System.out.println("Student list is empty");
            return;
        }

        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (students[i].getStdId() == id){

                found = true;

                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }
                students[count - 1] = null;
                count--;
            }
        }
        if (!found) {
            System.out.println("Student not found at ID: "+id);
        }else {
            System.out.println("Student removed successfully");
        }
    }


    public  Student updateStudent(int id , Student student)
    {
        if (students == null || count == 0) {
            System.out.println("Student not available.");
            return null;
        }

        for (int i = 0; i < count; i++) {
            if (students[i].getStdId() == id){
                students[i] = student;
                System.out.println("Student updated successfully.");
                return student;
            }
        }
        System.out.println("Student not found at ID: "+id);
        return null;
    }

    public  Student searchStudent(int id)
    {
        if (students == null || count == 0) {
            System.out.println("Student not available.");
            return null;
        }
        for (int i = 0; i < count; i++) {
            if (students[i].getStdId() == id){
                return students[i];
            }
        }
        System.out.println("Student not found at ID: "+id);
        return null;
    }

    public Student[] getStudents() {
        return students;
    }

    public int getCount() {
        return count;
    }
}
