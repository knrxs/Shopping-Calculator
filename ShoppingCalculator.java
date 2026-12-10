
import java.util.Scanner;

public class ShoppingCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Customer Information
        System.out.println("===== SHOPPING CALCULATOR =====");

        System.out.print("\nEnter customer name: ");
        String name = input.nextLine();

        // Product 1
        System.out.print("\nEnter Product 1 price: ");
        double price1 = input.nextDouble();

        System.out.print("Enter Product 1 quantity: ");
        int quantity1 = input.nextInt();

        // Product 2
        System.out.print("\nEnter Product 2 price: ");
        double price2 = input.nextDouble();

        System.out.print("Enter Product 2 quantity: ");
        int quantity2 = input.nextInt();

        // Product 3
        System.out.print("\nEnter Product 3 price: ");
        double price3 = input.nextDouble();

        System.out.print("Enter Product 3 quantity: ");
        int quantity3 = input.nextInt();

        // Calculate Total
        double subtotal1 = price1 * quantity1;
        double subtotal2 = price2 * quantity2;
        double subtotal3 = price3 * quantity3;

        double total = subtotal1 + subtotal2 + subtotal3;

        // Discount Calculation
        double discountRate;

        if (total >= 5000) {
            discountRate = 0.20;
        } else if (total >= 3000) {
            discountRate = 0.15;
        } else if (total >= 1000) {
            discountRate = 0.10;
        } else {
            discountRate = 0;
        }

        double discountAmount = total * discountRate;
        double finalPrice = total - discountAmount;

        // Display Receipt
        System.out.println("\n===== RECEIPT =====");

        System.out.println("Customer: " + name);

        System.out.println("Product 1: " + quantity1
                + " x " + price1 + " = " + subtotal1);

        System.out.println("Product 2: " + quantity2
                + " x " + price2 + " = " + subtotal2);

        System.out.println("Product 3: " + quantity3
                + " x " + price3 + " = " + subtotal3);

        System.out.printf("Total Purchase: %.2f%n", total);
        System.out.printf("Discount: %.0f%%%n", discountRate * 100);
        System.out.printf("Discount Amount: %.2f%n", discountAmount);
        System.out.printf("Final Price: %.2f%n", finalPrice);

        // Payment
        System.out.print("\nEnter Payment: ");
        double payment = input.nextDouble();

        // Payment Processing
        if (payment > finalPrice) {

            double change = payment - finalPrice;

            System.out.printf("Change: %.2f%n", change);

        } else if (payment == finalPrice) {

            System.out.println("Exact Payment");

        } else {

            double balance = finalPrice - payment;

            System.out.println("Insufficient Balance");
            System.out.printf("Remaining Balance: %.2f%n", balance);
        }

        System.out.println("\nThank you for shopping!");

        input.close();
    }
}
