package EmployeeCollections;
import java.util.*;
import java.util.stream.Collectors;
public class Q03_EmployeeStatus {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();
        System.out.println("Active employees:");
        empList.stream().filter(e -> e.getStatus().equals("active")).forEach(System.out::println);
        System.out.println("Inactive employees:");
        empList.stream().filter(e -> e.getStatus().equals("inactive")).forEach(System.out::println);
    }
}
