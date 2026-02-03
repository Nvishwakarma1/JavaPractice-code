package D3A3;

import java.util.Scanner;
class D3Result {
    static void checkMarks(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Invalid Marks");
        }
        if (marks >= 35) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter marks: ");
            int marks = sc.nextInt();
            checkMarks(marks);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}