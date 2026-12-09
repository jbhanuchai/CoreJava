package EmployeeCollections;
import java.util.*;
import java.util.stream.Collectors;
public class Q11_TotalSalary {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();
        System.out.println("Total salary: " + empList.stream().mapToDouble(Employee::getSalary).sum());
    }
}
