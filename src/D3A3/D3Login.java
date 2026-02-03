package D3A3;

import java.util.Scanner;

class D3Login {
    static void authenticate(String user, String pass) {
        if (!user.equals("admin") || !pass.equals("1234")) {
            throw new RuntimeException("Invalid Login");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String u = sc.next();

        System.out.print("Enter password: ");
        String p = sc.next();

        try {
            authenticate(u, p);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Login Attempt Completed");
        }
    }
}