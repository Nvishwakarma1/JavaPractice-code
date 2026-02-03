package D5A5;
import java.util.ArrayList;
import java.util.List;

class student{
    int id;
    String name;
    double marks;

    student(int id, String name, double marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
    }
    void display(){
        System.out.println("ID: "+ id + ", Name:" + name + ", Marks: "+ marks);
    }
}
public class Studentmanagement {
    public static void main(String[] args) {
        List<student> students = new ArrayList<>();
        students.add(new student(11, "Rahul", 85.5));
        students.add(new student(12, "Ayesha", 80.5));
        students.add(new student(13, "Amit", 90));

        System.out.println("--- Student List ---");
        for (student s : students){
            s.display();
        }
    }
}
