package D4A4;

class Student {
    String name;
    int[] marks;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    void displayAnalysis() {
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total += marks[i]; // Accessing index i
        }

        double average = (double) total / marks.length;
        String result = (average >= 40) ? "Pass" : "Fail";

        System.out.println("Student: " + name);
        System.out.println("Total: " + total);
        System.out.println("Average: " + (int)average);
        System.out.println("Result: " + result);
    }
}

public class studantMA {
    public static void main(String[] args) {
        int[] ayeshaMarks = {80, 85, 75};
        Student student = new Student("Ayesha", ayeshaMarks);
        student.displayAnalysis();
    }
}
