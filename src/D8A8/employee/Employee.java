package D8A8.employee;

public class Employee {
    public int empId;
    protected double salary;
    String departmentName;
    private String empPassword;

    public Employee(int empId, double salary, String departmentName, String empPassword) {
        this.empId = empId;
        this.salary = salary;
        this.departmentName = departmentName;
        this.empPassword = empPassword;
    }

    public void showEmployeeDetails() {
        System.out.println("--- Employee Details ---");
        System.out.println("Employee ID: " + empId);
        System.out.println("Department: " + departmentName);
        System.out.println("Salary: " + salary);
        System.out.println("Password: " + empPassword);
    }
}
