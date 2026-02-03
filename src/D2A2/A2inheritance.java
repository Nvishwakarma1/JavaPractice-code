class Employee1 {
    double salary = 40000;
}

class Manager1 extends Employee1 {
    double bonus = 15000;

    void displaySalary() {
        System.out.println("Base Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + (salary + bonus));
    }
}

public class A2inheritance {
    public static void main(String[] args) {
        Manager1 m = new Manager1();
        m.displaySalary();
    }
}