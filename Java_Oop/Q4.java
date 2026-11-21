import java.util.Scanner;

// Base class representing a rentable vehicle
class Vehicle {
    protected double dailyRate;

    public Vehicle(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public double calculateRentalCharge(int rentalDays) {
        return dailyRate * rentalDays;
    }

    public String getVehicleType() {
        return "Vehicle";
    }
}

// Derived class for Car with daily rate 1500.0
class Car extends Vehicle {
    public Car() {
        super(1500.0);
    }

    @Override
    public String getVehicleType() {
        return "Car";
    }
}

// Derived class for Bike with daily rate 600.0
class Bike extends Vehicle {
    public Bike() {
        super(600.0);
    }

    @Override
    public String getVehicleType() {
        return "Bike";
    }
}

// Derived class for Truck with daily rate 3000.0
class Truck extends Vehicle {
    public Truck() {
        super(3000.0);
    }

    @Override
    public String getVehicleType() {
        return "Truck";
    }
}

public class Q4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int vehicleType = scanner.nextInt();
        int rentalDays = scanner.nextInt();

        // Base class reference used for runtime polymorphism
        Vehicle vehicle;

        if (vehicleType == 1) {
            vehicle = new Car();
        } else if (vehicleType == 2) {
            vehicle = new Bike();
        } else if (vehicleType == 3) {
            vehicle = new Truck();
        } else {
            System.out.println("Invalid vehicle type.");
            scanner.close();
            return;
        }

        System.out.println("Vehicle Type: " + vehicle.getVehicleType());
        System.out.printf("Rental Charge: %.2f%n", vehicle.calculateRentalCharge(rentalDays));

        scanner.close();
    }
}
