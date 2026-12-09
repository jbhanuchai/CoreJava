package EmployeeCollections;
import java.util.*;
public class EmployeeData {
    public static List<Employee> getEmployees() {
        List<Employee> empList = new ArrayList<>();
        empList.add(new Employee(101,"Lohith","CSE","Male","active",2000));
        empList.add(new Employee(102,"Sankar","EEE","Male","inactive",25000));
        empList.add(new Employee(103,"Sankar1","EEE","Male","inactive",25000));
        empList.add(new Employee(104,"Priya","CSE","Female","active",45000));
        empList.add(new Employee(105,"Divya","EEE","Female","active",35000));
        empList.add(new Employee(106,"Rahul","IT","Male","active",50000));
        empList.add(new Employee(107,"Sneha","IT","Female","inactive",40000));
        return empList;
    }
}
