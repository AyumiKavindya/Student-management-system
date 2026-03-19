package studentdatabaseapp;
import java.util.Scanner;

public class Login {
    public static boolean login() {

        Scanner input = new Scanner(System.in);

        String correctUsername = "admin";
        String correctPassword = "1234";

        int attempts = 3;

        while (attempts > 0) {

            System.out.println("===== Student Management System Login =====");

            System.out.print("Enter Username: ");
            String username = input.nextLine();

            System.out.print("Enter Password: ");
            String password = input.nextLine();

            if (username.equals(correctUsername) && password.equals(correctPassword)) {
                System.out.println("Login Successful!\n");
                return true;
            } else {
                attempts--;
                System.out.println("Invalid login! Attempts remaining: " + attempts);
            }
        }

        return false;
    }
}
