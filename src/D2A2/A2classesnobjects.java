class classesnobjects {
    int id;
    String name;
    double marks;

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks);
    }
}
public class A2classesnobjects {
    public static void main(String[] args) {
        classesnobjects s1 = new classesnobjects();
        s1.id = 101;
        s1.name = "Rahul";
        s1.marks = 85.5;

        classesnobjects s2 = new classesnobjects();
        s2.id = 102;
        s2.name = "Anjali";
        s2.marks = 90.0;

        s1.display();
        s2.display();
    }
}