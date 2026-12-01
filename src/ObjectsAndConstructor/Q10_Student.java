package ObjectsAndConstructor;
class Student {
    String name, grade;
    String[] courses = new String[10];
    int count;
    Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
    }
    void addCourse(String value) {
        if (count < courses.length) courses[count++] = value;
        else System.out.println("Collection is full.");
    }
    void removeCourse(String value) {
        for (int i = 0; i < count; i++) {
            if (courses[i].equals(value)) {
                for (int j = i; j < count - 1; j++) courses[j] = courses[j + 1];
                courses[--count] = null;
                return;
            }
        }
        System.out.println("Course not found.");
    }
    void display() {
        System.out.println("Name: " + name + ", Grade: " + grade);
        for (int i = 0; i < count; i++) System.out.println(courses[i]);
    }
}
public class Q10_Student {
    public static void main(String[] args) {
        Student student = new Student("Rama", "A");
        student.addCourse("Java");
        student.addCourse("SQL");
        student.display();
        student.removeCourse("SQL");
        System.out.println("Updated courses:");
        student.display();
    }
}
