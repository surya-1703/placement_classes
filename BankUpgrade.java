
class BankAccount {

    int accountNumber;
    String holderName;
    double balance;

    // Parameterized Constructor
    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Display Account Details
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }

    // Withdraw Method
    void withdraw(double amount) {
        balance = balance - amount;
        System.out.println("Withdrawal Successful");
    }
}

class SavingsAccount extends BankAccount {

    double interestRate;
    double minimumBalance;

    // Copy Constructor
    SavingsAccount(BankAccount b, double interestRate, double minimumBalance) {

        super(b.accountNumber, b.holderName, b.balance);

        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Overriding Withdraw Method
    @Override
    void withdraw(double amount) {

        if (balance - amount >= minimumBalance) {

            balance = balance - amount;
            System.out.println("Withdrawal Successful");

        } else {

            System.out.println("Withdrawal Rejected");
            System.out.println("Minimum Balance Must Be Maintained");
        }
    }

    // Credit Interest Method
    void creditInterest() {

        double interest = balance * interestRate / 100;

        balance = balance + interest;

        System.out.println("Interest Credited: " + interest);
    }
}

public class BankUpgrade {

    public static void main(String[] args) {

        // Existing Bank Account
        BankAccount b1 = new BankAccount(101, "Surya", 10000);

        // Create Savings Account as a Copy
        SavingsAccount s1 = new SavingsAccount(b1, 5, 2000);

        System.out.println("INITIAL SAVINGS ACCOUNT");
        s1.display();

        // Successful Withdrawal
        System.out.println("\nFIRST WITHDRAWAL");
        s1.withdraw(3000);

        // Rejected Withdrawal
        System.out.println("\nSECOND WITHDRAWAL");
        s1.withdraw(6000);

        // Credit Interest
        System.out.println("\nCREDIT INTEREST");
        s1.creditInterest();

        // Final Details
        System.out.println("\nFINAL ACCOUNT DETAILS");
        s1.display();
    }
}
