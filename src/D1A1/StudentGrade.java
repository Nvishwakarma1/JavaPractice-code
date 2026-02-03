package D1A1;

import java.util.Scanner;

public class StudentGrade {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter obtained marks (0-100): ");
        int marks = scanner.nextInt();
        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 75) {
            System.out.println("Grade: B");
        } else if (marks >= 60) {
            System.out.println("Grade: C");
        } else if (marks < 35 && marks >= 0) {
            System.out.println("Result: Fail");
        } else {
            System.out.println("Invalid input! Please enter marks between 0 and 100.");
        }

        scanner.close();
    }
}
