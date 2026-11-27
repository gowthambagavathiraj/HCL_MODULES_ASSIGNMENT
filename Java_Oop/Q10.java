import java.util.Scanner;

// Base class representing a product in an e-commerce catalog
class Product {
    protected int productId;
    protected String productName;
    protected double price;

    public Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public double calculateDiscount() {
        return 0.0;
    }
}

// Electronics category applies a 12% discount
class ElectronicsProduct extends Product {
    public ElectronicsProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    @Override
    public double calculateDiscount() {
        return price * 0.12;
    }
}

// Clothing category applies a 20% discount
class ClothingProduct extends Product {
    public ClothingProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    @Override
    public double calculateDiscount() {
        return price * 0.20;
    }
}

// Grocery category applies a 5% discount
class GroceryProduct extends Product {
    public GroceryProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    @Override
    public double calculateDiscount() {
        return price * 0.05;
    }
}

public class Q10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int productType = scanner.nextInt();
        int productId = scanner.nextInt();
        String productName = scanner.next();
        double price = scanner.nextDouble();

        // Base class reference used for runtime polymorphism
        Product product;

        if (productType == 1) {
            product = new ElectronicsProduct(productId, productName, price);
        } else if (productType == 2) {
            product = new ClothingProduct(productId, productName, price);
        } else if (productType == 3) {
            product = new GroceryProduct(productId, productName, price);
        } else {
            System.out.println("Invalid product type.");
            scanner.close();
            return;
        }

        double discount = product.calculateDiscount();
        double finalPrice = product.price - discount;

        System.out.println("Product ID: " + product.productId);
        System.out.println("Product Name: " + product.productName);
        System.out.printf("Discount: %.2f%n", discount);
        System.out.printf("Final Price: %.2f%n", finalPrice);

        scanner.close();
    }
}
