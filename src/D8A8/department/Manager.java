package D8A8.department;
import D8A8.employee.Employee;

public class Manager extends Employee {

    public Manager(int empId, double salary, String departmentName, String empPassword) {
        super(empId, salary, departmentName, empPassword);
    }

    public void accessEmployeeData() {
        System.out.println(empId);
        System.out.println(salary);
        // System.out.println(departmentName);  default
        // System.out.println(empPassword);  private
    }

    public static void main(String[] args) {
        Manager mgr = new Manager(201, 80000.0, "Operations", "ManagerPass123");
        mgr.accessEmployeeData();
        mgr.showEmployeeDetails();
    }
}
