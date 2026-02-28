package StudentManagementSystem;

public class Student {


    private final int stdId;
    private final String stdName;
    private final int stdMark;
    private final int stdAttendance;
    private final String grade;

    public Student(int stdId, String stdName, int stdMark, int stdAttendance) {
        this.stdId = stdId;
        this.stdName = stdName;
        this.stdMark = stdMark;
        this.stdAttendance = stdAttendance;
        this.grade = StudentGradeCalculator.calculateGrade(stdMark);
    }

    public int getStdId() {
        return stdId;
    }

    public String getStdName() {
        return  stdName;
    }

    public int getStdMark() {
        return stdMark;
    }

    public int getStdAttendance() {
        return stdAttendance;
    }

    public String getGrade() {
        return grade;
    }

    public String toString(){
        return stdId + "\t" + stdName + "\t" + stdMark + "\t" + stdAttendance+"\t"+grade;
    }
}
