package kha1;

public class Student extends Person{
    private String studentId;
    private float avg;

    public Student(String fullname, int age, String studentId, float avg) {
        super(fullname, age);
        this.studentId = studentId;
        this.avg = avg;
    }

    @Override
    public void display() {
        super.display();
        System.out.printf("\nID: %s - Avg: %.2f", studentId, avg);
    }
}
