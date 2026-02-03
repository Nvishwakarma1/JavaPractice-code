package D1A1;

import java.util.Scanner;

public class test {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        // read an integer from the user
        int x = sc.nextInt();

        if (x >= 0) {
            if (x == 0) {
                System.out.println("Entered no. is zero");
            } else {
                System.out.println("Entered no. is positive");
            }
        } else {
            System.out.println("Number is negative");
        }

    }
}
