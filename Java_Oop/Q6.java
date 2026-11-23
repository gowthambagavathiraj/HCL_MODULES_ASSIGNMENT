import java.util.Scanner;

// Base class representing a food delivery order
class Delivery {
    protected double orderAmount;

    public Delivery(double orderAmount) {
        this.orderAmount = orderAmount;
    }

    public double calculateDeliveryCharge() {
        return orderAmount;
    }
}

// Regular delivery adds a flat delivery fee of 40.0
class RegularDelivery extends Delivery {
    public RegularDelivery(double orderAmount) {
        super(orderAmount);
    }

    @Override
    public double calculateDeliveryCharge() {
        return orderAmount + 40.0;
    }
}

// Express delivery adds a 80.0 delivery fee plus a 5% service charge
class ExpressDelivery extends Delivery {
    public ExpressDelivery(double orderAmount) {
        super(orderAmount);
    }

    @Override
    public double calculateDeliveryCharge() {
        return orderAmount + 80.0 + (orderAmount * 5 / 100.0);
    }
}

public class Q6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int deliveryType = scanner.nextInt();
        double orderAmount = scanner.nextDouble();

        // Base class reference used for runtime polymorphism
        Delivery delivery;

        if (deliveryType == 1) {
            delivery = new RegularDelivery(orderAmount);
        } else if (deliveryType == 2) {
            delivery = new ExpressDelivery(orderAmount);
        } else {
            System.out.println("Invalid delivery type.");
            scanner.close();
            return;
        }

        System.out.printf("%.2f%n", delivery.calculateDeliveryCharge());

        scanner.close();
    }
}
