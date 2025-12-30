/Program to compute discount
/*
*Name:Zalik Barasa Juma
*Reg No: J77-10594-2024
*Description: Program to calculates discount of product
*/
import java.util.Scanner;

// Part a: Product class
class Product {
    // i. Private attributes
    private String name;
    private double price;
    
    // ii. Constructor to set both attributes
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
    
    // iii. Method to apply discount
    public void applyDiscount(double percentage) {
        // Calculate discount amount and reduce price
        double discountAmount = price * (percentage / 100);
        price = price - discountAmount;
    }
    
    // iv. Method to get the updated price
    public double getPrice() {
        return price;
    }
    
    // Optional: Getter for name if needed
    public String getName() {
        return name;
    }
}

// Part b: Main program
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // b.i. Create a Product object
        Product laptop = new Product("Laptop", 1000.00);
        
        // b.ii. Ask the user to enter a discount percentage
        System.out.println("Product: " + laptop.getName());
        System.out.print("Enter discount percentage (e.g., 10 for 10%): ");
        double discountPercentage = scanner.nextDouble();
        
        // b.iii. Apply the discount using the method
        laptop.applyDiscount(discountPercentage);
        
        // b.iv. Display the new price of the product
        System.out.printf("Original price: $999.99%n");
        System.out.printf("Discount applied: %.1f%%%n", discountPercentage);
        System.out.printf("New price: $%.2f%n", laptop.getPrice());
        
        scanner.close();
    }
}