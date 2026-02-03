package D1A1;

import java.util.Scanner;

public class LoginValidation {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String storedUsername = "Nagesh";
        String storedPassword = "password";

        System.out.print("Enter Username: ");
        String inputUser = scanner.nextLine();

        System.out.print("Enter Password: ");
        String inputPass = scanner.nextLine();


        if (inputUser.equals(storedUsername) && inputPass.equals(storedPassword)) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Login Failed. Invalid Username or Password.");
        }
    }
}
