package Encapsulation;

class Employee {
    private int employee_id;
    private String employee_name;
    private double employee_salary;
    public Employee(double employee_salary) {
        this.employee_salary = employee_salary;
    }
    public String getEmployeeSalary() {
        return String.format("$%,.2f", employee_salary);
    }
    public int getEmployeeId() {
        return employee_id;
    }
    public void setEmployeeId(int employee_id) {
        this.employee_id = employee_id;
    }
    public String getEmployeeName() {
        return employee_name;
    }
    public void setEmployeeName(String employee_name) {
        this.employee_name = employee_name;
    }
}
public class Q04_Employee {
    public static void main(String[] args) {
        Employee employee = new Employee(60000);
        employee.setEmployeeId(101);
        employee.setEmployeeName("John");
        System.out.println("ID: " + employee.getEmployeeId());
        System.out.println("Name: " + employee.getEmployeeName());
        System.out.println("Salary: " + employee.getEmployeeSalary());
    }
}
