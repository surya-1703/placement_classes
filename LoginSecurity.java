class User {

    String username;
    int attempts = 0;
    boolean locked = false;

    // Static variable
    static int maxAttempts;

    // Static block
    static {
        maxAttempts = 3;
        System.out.println("Login Security Policy Loaded!");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
        System.out.println();
    }

    // Constructor
    User(String username) {
        this.username = username;
    }

    // Method to handle incorrect password
    void incorrectPassword() {

        if (locked) {
            System.out.println(username + " account is already locked.");
            return;
        }

        attempts++;

        System.out.println(username + " - Incorrect Password!");
        System.out.println("Attempts: " + attempts);

        if (attempts >= maxAttempts) {
            locked = true;
            System.out.println("Account Locked!");
        }

        System.out.println();
    }

    // Static method to check login eligibility
    static boolean checkEligibility(User u) {

        return !u.locked && u.attempts < maxAttempts;
    }

    // Display user details
    void display() {
        System.out.println("Username: " + username);
        System.out.println("Login Attempts: " + attempts);
        System.out.println("Account Status: " +
                           (locked ? "Locked" : "Active"));
        System.out.println();
    }
}

public class LoginSecurity {

    public static void main(String[] args) {

        // Creating user objects
        User u1 = new User("Surya");
        User u2 = new User("Arun");

        // User 1 enters incorrect password
        u1.incorrectPassword();
        u1.incorrectPassword();
        u1.incorrectPassword();

        // User 2 enters incorrect password
        u2.incorrectPassword();

        // Checking login eligibility
        System.out.println("LOGIN ELIGIBILITY");

        System.out.println("Surya: " +
            User.checkEligibility(u1));

        System.out.println("Arun: " +
            User.checkEligibility(u2));

        // Display user details
        System.out.println("\nUSER DETAILS");

        u1.display();
        u2.display();
    }
}