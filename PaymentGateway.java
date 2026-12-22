
abstract class Payment {

    final int transactionId;
    double amount;

    Payment(int transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    void validateTransaction() {
        if (amount > 0) {
            System.out.println("Transaction Validation Successful");
        } else {
            System.out.println("Invalid Payment Amount");
        }
    }

    abstract void processPayment();

    void displayDetails() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payment Amount: Rs." + amount);
    }
}

class CreditCard extends Payment {

    CreditCard(int transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Processing Credit Card Payment...");
        System.out.println("Credit Card Payment Successful");
    }
}

class UPI extends Payment {

    UPI(int transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Processing UPI Payment...");
        System.out.println("UPI Payment Successful");
    }
}

class NetBanking extends Payment {

    NetBanking(int transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Processing Net Banking Payment...");
        System.out.println("Net Banking Payment Successful");
    }
}

public class PaymentGateway {

    public static void main(String[] args) {

        CreditCard c1 = new CreditCard(101, 5000);

        UPI u1 = new UPI(102, 2000);

        NetBanking n1 = new NetBanking(103, 3000);

        System.out.println("CREDIT CARD PAYMENT");
        c1.displayDetails();
        c1.validateTransaction();
        c1.processPayment();

        System.out.println("\nUPI PAYMENT");
        u1.displayDetails();
        u1.validateTransaction();
        u1.processPayment();

        System.out.println("\nNET BANKING PAYMENT");
        n1.displayDetails();
        n1.validateTransaction();
        n1.processPayment();
    }
}
