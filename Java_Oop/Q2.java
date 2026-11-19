import java.util.Scanner;

// Base class representing a bank account
class BankAccount {
    protected int accountNumber;
    protected double balance;

    public BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public double calculateFinalBalance() {
        return balance;
    }
}

// Derived class for savings accounts that earn interest
class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(int accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    @Override
    public double calculateFinalBalance() {
        return balance + (balance * interestRate / 100.0);
    }
}

// Derived class for current accounts that include an overdraft limit
class CurrentAccount extends BankAccount {
    private double overdraftLimit;

    public CurrentAccount(int accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public double calculateFinalBalance() {
        return balance + overdraftLimit;
    }
}

public class Q2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int accountType = scanner.nextInt();
        int accountNumber = scanner.nextInt();
        double balance = scanner.nextDouble();

        // Base class reference used for runtime polymorphism
        BankAccount account;

        if (accountType == 1) {
            double interestRate = scanner.nextDouble();
            account = new SavingsAccount(accountNumber, balance, interestRate);
        } else if (accountType == 2) {
            double overdraftLimit = scanner.nextDouble();
            account = new CurrentAccount(accountNumber, balance, overdraftLimit);
        } else {
            System.out.println("Invalid account type.");
            scanner.close();
            return;
        }

        System.out.printf("%.2f%n", account.calculateFinalBalance());

        scanner.close();
    }
}
