package EmployeeCollections;
import java.util.*;
import java.util.stream.Collectors;
public class Q05_DepartmentMaxSalary {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();
        empList.stream().collect(Collectors.groupingBy(Employee::getDepName, Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)))).forEach((dept, employee) -> employee.ifPresent(e -> System.out.println(dept + ": " + e.getSalary())));
    }
}
