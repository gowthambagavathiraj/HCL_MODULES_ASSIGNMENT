import java.util.Scanner;

// Interface defining the contract for payment fee calculation
interface Payment {
    double calculateFee(double amount);
}

// Credit card payment charges a 2% transaction fee
class CreditCardPayment implements Payment {
    @Override
    public double calculateFee(double amount) {
        return amount * 0.02;
    }
}

// UPI payment charges a 0.5% transaction fee
class UpiPayment implements Payment {
    @Override
    public double calculateFee(double amount) {
        return amount * 0.005;
    }
}

// Wallet payment charges a 1% transaction fee
class WalletPayment implements Payment {
    @Override
    public double calculateFee(double amount) {
        return amount * 0.01;
    }
}

public class Q3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int paymentType = scanner.nextInt();
        double paymentAmount = scanner.nextDouble();

        // Interface reference used for runtime polymorphism
        Payment payment;

        if (paymentType == 1) {
            payment = new CreditCardPayment();
        } else if (paymentType == 2) {
            payment = new UpiPayment();
        } else if (paymentType == 3) {
            payment = new WalletPayment();
        } else {
            System.out.println("Invalid payment type.");
            scanner.close();
            return;
        }

        double transactionFee = payment.calculateFee(paymentAmount);
        double finalAmount = paymentAmount + transactionFee;

        System.out.printf("Payment Amount: %.2f%n", paymentAmount);
        System.out.printf("Transaction Fee: %.2f%n", transactionFee);
        System.out.printf("Final Amount: %.2f%n", finalAmount);

        scanner.close();
    }
}
