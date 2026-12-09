package EmployeeCollections;
import java.util.*;
import java.util.stream.Collectors;
public class Q04_MaxMinSalary {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();
        empList.stream().max(Comparator.comparingDouble(Employee::getSalary)).ifPresent(e -> System.out.println("Max: " + e));
        empList.stream().min(Comparator.comparingDouble(Employee::getSalary)).ifPresent(e -> System.out.println("Min: " + e));
    }
}
