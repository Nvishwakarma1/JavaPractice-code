package D1A1;

import java.util.Scanner;

public class ElectricityBill {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter total units consumed: ");
        int units = scanner.nextInt();
        double totalBill = 0;

        if (units <= 100) {
            totalBill = units * 3;
        } else if (units <= 200) {
            totalBill = (100 * 3) + ((units - 100) * 5);
            // 3 rs. for first 100, 100-units for 5 rs. next units
        } else {
            totalBill = (100 * 3) + (100 * 5) + ((units - 200) * 7);
        }

        System.out.println("Total Units: " + units);
        System.out.println("Total Bill Amount: " + totalBill);

        scanner.close();
    }
}
