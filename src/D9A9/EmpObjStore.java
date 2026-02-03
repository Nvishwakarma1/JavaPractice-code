package D9A9;

import java.io.*;

public class EmpObjStore implements Serializable {
    int id;
    String name;
    double salary;
    EmpObjStore(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}
class EmployeeStorage {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        EmpObjStore emp = new EmpObjStore(101, "Rahul Sharma", 50000);

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("employee.ser"));
        oos.writeObject(emp);
        oos.close();
        System.out.println("Object serialized (saved) to ");

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("employee.ser"));
        EmpObjStore empRead = (EmpObjStore) ois.readObject();
        ois.close();

        System.out.println("\n--- Employee Details ---");
        System.out.println(empRead);
    }
}