package EmployeeCollections;
public class Employee {
    private int empId;
    private String empName, depName, gender, status;
    private double salary;
    public Employee(int empId, String empName, String depName, String gender, String status, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.depName = depName;
        this.gender = gender;
        this.status = status;
        this.salary = salary;
    }
    public int getEmpId() { return empId; }
    public String getEmpName() { return empName; }
    public String getDepName() { return depName; }
    public String getGender() { return gender; }
    public String getStatus() { return status; }
    public double getSalary() { return salary; }
    @Override
    public String toString() {
        return empId + " " + empName + " " + depName + " " + gender + " " + status + " " + salary;
    }
}
