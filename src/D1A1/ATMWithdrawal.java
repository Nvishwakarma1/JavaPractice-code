package D1A1;

import java.util.Scanner;

public class ATMWithdrawal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double balance = 10000.00;

        System.out.println("Current Balance: " + balance);
        System.out.println("Enter withdrawal amount: ");
        double withdrawalAmount = scanner.nextDouble();
        if (withdrawalAmount <= balance) {
            balance = balance - withdrawalAmount;
            System.out.println("Withdrawal Successful.");
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance.");
        }
    }
}
