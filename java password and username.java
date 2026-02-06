import java.io.Console;

public class LoginSystem {
    public static void main(String[] args) {
        String validUsername = "Dawn";
        String validPassword = "Dawn5357.";
        int attempts = 3;
        Console console = System.console();

        if (console == null) {
            System.out.println("Run this program in a terminal or IDE that supports console input.");
            return;
        }

        while (attempts > 0) {
            String username = console.readLine("Enter username: ");
            char[] passwordArray = console.readPassword("Enter password: ");
            String password = new String(passwordArray);

            if (username.equals(validUsername) && password.equals(validPassword)) {
                System.out.println("Login successful!");
                return;
            } else {
                attempts--;
                System.out.println("Invalid credentials. Attempts left: " + attempts);
            }
        }
        System.out.println("Too many failed attempts. Access denied!");
    }
}
