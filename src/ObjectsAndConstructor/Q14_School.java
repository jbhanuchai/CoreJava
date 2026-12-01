package ObjectsAndConstructor;
class School {
    String[] students = new String[10];
    String[] teachers = new String[10];
    String[] classes = new String[10];
    int studentCount, teacherCount, classCount;
    void addStudent(String value) {
        if (studentCount < students.length) students[studentCount++] = value;
        else System.out.println("Collection is full.");
    }
    void removeStudent(String value) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].equals(value)) {
                for (int j = i; j < studentCount - 1; j++) students[j] = students[j + 1];
                students[--studentCount] = null;
                return;
            }
        }
        System.out.println("Student not found.");
    }
    void addTeacher(String value) {
        if (teacherCount < teachers.length) teachers[teacherCount++] = value;
        else System.out.println("Collection is full.");
    }
    void removeTeacher(String value) {
        for (int i = 0; i < teacherCount; i++) {
            if (teachers[i].equals(value)) {
                for (int j = i; j < teacherCount - 1; j++) teachers[j] = teachers[j + 1];
                teachers[--teacherCount] = null;
                return;
            }
        }
        System.out.println("Teacher not found.");
    }
    void createClass(String name) {
        if (classCount < classes.length) classes[classCount++] = name;
        else System.out.println("Class collection is full.");
    }
    void display() {
        System.out.println("Students:");
        for (int i = 0; i < studentCount; i++) System.out.println(students[i]);
        System.out.println("Teachers:");
        for (int i = 0; i < teacherCount; i++) System.out.println(teachers[i]);
        System.out.println("Classes:");
        for (int i = 0; i < classCount; i++) System.out.println(classes[i]);
    }
}
public class Q14_School {
    public static void main(String[] args) {
        School school = new School();
        school.addStudent("Rama");
        school.addStudent("Krishna");
        school.addTeacher("Anita");
        school.addTeacher("John");
        school.createClass("Grade 10");
        school.display();
        school.removeStudent("Krishna");
        school.removeTeacher("John");
        System.out.println("Updated school:");
        school.display();
    }
}
