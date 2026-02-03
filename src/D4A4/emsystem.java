package D4A4;

abstract class Employee {
    int id;
    String name;
    // Constructor
    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
    // Abstract method
    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee: " + name);
        System.out.println("Salary: " + calculateSalary());
        System.out.println("--------------");
    }
}
class FullTimeEmployee extends Employee {
    double monthlySalary;
    FullTimeEmployee(int id, String name, double monthlySalary) {
        super(id, name); // Passes data to the abstract class constructor
        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    double hourlyRate;
    int hoursWorked;

    PartTimeEmployee(int id, String name, double hourlyRate, int hoursWorked) {
        super(id, name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    double calculateSalary() {

        return hourlyRate * hoursWorked;
    }
}

public class emsystem {
    public static void main(String[] args) {
        Employee[] employees = new Employee[1];

        employees[0] = new FullTimeEmployee(101, "Ravi", 45000);
//        employees[1] = new PartTimeEmployee(102, "Alice", 500, 40);

        // Display
        for (Employee emp : employees) {
            emp.displayDetails();
        }
    }
}
