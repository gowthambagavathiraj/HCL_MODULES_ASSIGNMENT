import java.util.Scanner;


class Employee {
    protected String employeeName;

    public Employee(String employeeName) {
        this.employeeName = employeeName;
    }

    public double calculateBonus() {
        return 0.0;
    }

    public double calculateBonus(double amount) {
        return 0.0;
    }
}


class TechnicalEmployee extends Employee {
    private double basicSalary;
    private int rating;

    public TechnicalEmployee(String employeeName, double basicSalary, int rating) {
        super(employeeName);
        this.basicSalary = basicSalary;
        this.rating = rating;
    }

    @Override
    public double calculateBonus() {
        return basicSalary * rating * 2 / 100.0;
    }

   
    public double calculateBonus(double salary, int employeeRating) {
        return salary * employeeRating * 2 / 100.0;
    }
}


class SalesEmployee extends Employee {
    private double salesAmount;

    public SalesEmployee(String employeeName, double salesAmount) {
        super(employeeName);
        this.salesAmount = salesAmount;
    }

    @Override
    public double calculateBonus() {
        return salesAmount * 3 / 100.0;
    }

   
    @Override
    public double calculateBonus(double amount) {
        return amount * 3 / 100.0;
    }
}

public class Q5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int employeeType = scanner.nextInt();
        String employeeName = scanner.next();

    
        Employee employee;
        double baseEarnings;

        if (employeeType == 1) {
            double basicSalary = scanner.nextDouble();
            int rating = scanner.nextInt();
            employee = new TechnicalEmployee(employeeName, basicSalary, rating);
            baseEarnings = basicSalary;
        } else if (employeeType == 2) {
            double salesAmount = scanner.nextDouble();
            employee = new SalesEmployee(employeeName, salesAmount);
            baseEarnings = salesAmount;
        } else {
            System.out.println("Invalid employee type.");
            scanner.close();
            return;
        }

        double bonus = employee.calculateBonus();
        double totalEarnings = baseEarnings + bonus;

        System.out.println("Employee Name: " + employee.employeeName);
        System.out.printf("Bonus: %.2f%n", bonus);
        System.out.printf("Total Earnings: %.2f%n", totalEarnings);

        scanner.close();
    }
}
