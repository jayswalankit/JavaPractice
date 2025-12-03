public class Student {
    String studentName;
    int id;
    float marks;

    public Student(String studentName, int id, float marks) {
        this.studentName = studentName;
        this.marks = marks;
        this.id = id;
    }

    public float getMarks() {
        return marks;
    }
}
