package EmployeeCollections;
import java.util.*;
import java.util.stream.Collectors;
public class Q09_SortByName {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();
        empList.stream().sorted(Comparator.comparing(Employee::getEmpName)).forEach(System.out::println);
    }
}
