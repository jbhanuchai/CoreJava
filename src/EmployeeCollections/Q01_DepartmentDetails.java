package EmployeeCollections;
import java.util.*;
import java.util.stream.Collectors;
public class Q01_DepartmentDetails {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();
        empList.stream().collect(Collectors.groupingBy(Employee::getDepName)).forEach((dept, employees) -> {
            System.out.println(dept);
            employees.forEach(System.out::println);
        });
    }
}
