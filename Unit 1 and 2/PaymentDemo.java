// Abstract class
abstract class Payment {
    
    // Abstract method
    abstract void pay(double amount);
}

// Subclass 1: Credit Card
class CreditCardPayment extends Payment {
    void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card.");
    }
}

// Subclass 2: UPI
class UPIPayment extends Payment {
    void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI.");
    }
}

// Subclass 3: Net Banking
class NetBankingPayment extends Payment {
    void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Net Banking.");
    }
}

// Main class
public class PaymentDemo {
    public static void main(String[] args) {

        Payment p1 = new CreditCardPayment();
        Payment p2 = new UPIPayment();
        Payment p3 = new NetBankingPayment();

        p1.pay(5000);
        p2.pay(1500);
        p3.pay(3000);
    }
}