package day07;

class Student {
    int id;
    String name;
    Student(int id,String name){
        this.id = id;
        this.name = name;
    }
    void display(){
        System.out.println("Student ID: "+id);
        System.out.println("Student Name: "+name);
    }
}

public class Q09_CreateObject{
    public static void main(String[] args){
        Student s1 = new Student(101,"John");
        Student s2 = new Student(102,"David");
        System.out.println("First Student Details:");
        s1.display();
        System.out.println("Second Student Details:");
        s2.display();
    }
}