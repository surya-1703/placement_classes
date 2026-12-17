class BankAccount {

    int accountNumber;
    double balance;

    // Static variable shared by all accounts
    static double interestRate = 6.0;

    // Constructor
    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Static method to change common interest rate
    static void changeInterestRate(double rate) {
        interestRate = rate;
    }

    // Static method to calculate interest
    static double calculateInterest(double balance) {
        return (balance * interestRate) / 100;
    }

    // Display account details
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Interest Amount: " +
                           calculateInterest(balance));
        System.out.println();
    }
}

public class BankAccountDemo {
    public static void main(String[] args) {

        // Creating three account objects
        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);
        BankAccount a3 = new BankAccount(103, 30000);

        System.out.println("INITIAL INTEREST RATE: 6%");

        a1.display();
        a2.display();
        a3.display();

        // Changing common interest rate
        BankAccount.changeInterestRate(8.0);

        System.out.println("REVISED INTEREST RATE: 8%");

        a1.display();
        a2.display();
        a3.display();

        // Creating a new account after rate revision
        BankAccount a4 = new BankAccount(104, 40000);

        System.out.println("NEW ACCOUNT DETAILS:");
        a4.display();
    }
}