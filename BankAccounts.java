
class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) {
        return balance;
    }
}

// Savings Account
class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    public double withdraw(double amount) {

        if (balance - amount >= 5000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Minimum balance of Rs.5000 required");
            return balance;
        }
    }
}

// Current Account
class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    public double withdraw(double amount) {

        if (amount <= balance + 50000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Overdraft limit exceeded");
            return balance;
        }
    }
}

// Senior Citizen Account
class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    public double withdraw(double amount) {

        if (amount <= balance + 2000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Withdrawal limit exceeded");
            return balance;
        }
    }
}

// Main Class
public class BankAccounts {

    public static void main(String[] args) {

        BankAccount b;

        SavingsAccount s = new SavingsAccount(101, 20000);
        CurrentAccount c = new CurrentAccount(102, 30000);
        SeniorCitizenAccount sc = new SeniorCitizenAccount(103, 15000);

        b = s;
        System.out.println("Savings Balance: " + b.withdraw(10000));

        b = c;
        System.out.println("Current Balance: " + b.withdraw(40000));

        b = sc;
        System.out.println("Senior Citizen Balance: " + b.withdraw(16000));
    }
}

