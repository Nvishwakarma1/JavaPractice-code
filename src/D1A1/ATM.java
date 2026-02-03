package D1A1;

import java.util.Scanner;

class ATM {
    static void withdraw(int balance, int amount) {
        if (amount > balance) {
            throw new RuntimeException("Insufficient Balance");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 5000;

        System.out.print("Enter amount: ");
        int amount = sc.nextInt();

        try {
            withdraw(balance, amount);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        } finally {
            sc.close();
            System.out.println("Transaction Finished");
        }
    }
}

//D3 A3