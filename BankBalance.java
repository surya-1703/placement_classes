abstract class BankAccount {

    final int accountNumber;
    final double MIN_BALANCE = 1000;
    private double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: Rs." + amount);
    }

    double getBalance() {
        return balance;
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: Rs." + balance);
    }

    void updateBalance(double amount) {
        balance = amount;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (getBalance() - amount >= MIN_BALANCE) {
            updateBalance(getBalance() - amount);
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance must be maintained!");
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= getBalance()) {
            updateBalance(getBalance() - amount);
            System.out.println("Current account withdrawal successful");
        } else {
            System.out.println("Insufficient balance!");
        }
    }
}

public class BankBalance {
    public static void main(String[] args) {

        SavingsAccount s1 = new SavingsAccount(101, 10000);

        CurrentAccount c1 = new CurrentAccount(102, 5000);

        System.out.println("SAVINGS ACCOUNT");
        s1.deposit(2000);
        s1.withdraw(3000);
        s1.displayBalance();

        System.out.println("\nCURRENT ACCOUNT");
        c1.deposit(1000);
        c1.withdraw(4000);
        c1.displayBalance();
    }
}
