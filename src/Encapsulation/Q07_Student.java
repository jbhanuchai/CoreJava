package Encapsulation;

class Student {
    private int student_id;
    private String student_name;
    private int[] grades;
    private int gradeCount;
    public Student() {
        grades = new int[10];
    }
    public void addGrade(int grade) {
        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade");
        } else if (gradeCount == grades.length) {
            System.out.println("Grade storage is full");
        } else {
            grades[gradeCount++] = grade;
        }
    }
    public void displayGrades() {
        System.out.print("Grades: ");
        for (int i = 0; i < gradeCount; i++) {
            System.out.print(grades[i] + " ");
        }
        System.out.println();
    }
    public int getStudentId() {
        return student_id;
    }
    public void setStudentId(int student_id) {
        this.student_id = student_id;
    }
    public String getStudentName() {
        return student_name;
    }
    public void setStudentName(String student_name) {
        this.student_name = student_name;
    }
}
public class Q07_Student {
    public static void main(String[] args) {
        Student student = new Student();
        student.setStudentId(101);
        student.setStudentName("Alice");
        student.addGrade(85);
        student.addGrade(95);
        student.addGrade(105);
        System.out.println("ID: " + student.getStudentId());
        System.out.println("Name: " + student.getStudentName());
        student.displayGrades();
    }
}
