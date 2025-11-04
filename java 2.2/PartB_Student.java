import java.io.Serializable;

class PartB_Student implements Serializable {
    private int studentID;
    private String name;
    private double grade;

    public PartB_Student(int studentID, String name, double grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return "Student ID: " + studentID +
               ", Name: " + name +
               ", Grade: " + grade;
    }
}
