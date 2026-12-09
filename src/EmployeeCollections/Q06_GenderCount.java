package EmployeeCollections;
import java.util.*;
import java.util.stream.Collectors;
public class Q06_GenderCount {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();
        System.out.println(empList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting())));
    }
}
