class Bank {

    // Final interest rate (cannot be changed)
    final double interestRate = 5.0; // 5%

    // Method to calculate interest
    double calculateInterest(double amount) {
        return (amount * interestRate) / 100;
    }
}

// Main class
public class BankInterestDemo {
    public static void main(String[] args) {

        Bank b = new Bank();

        double amount1 = 10000;
        double amount2 = 25000;

        System.out.println("Interest for Customer 1: ₹" + b.calculateInterest(amount1));
        System.out.println("Interest for Customer 2: ₹" + b.calculateInterest(amount2));
    }
}