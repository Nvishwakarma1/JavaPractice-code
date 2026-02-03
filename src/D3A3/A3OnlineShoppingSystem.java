package D3A3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ==========================================
// RENAME CLASSES TO AVOID DUPLICATE ERROR
// ==========================================

class ShopProduct {
    private int productId;
    private String productName;
    private double price;

    public ShopProduct(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getProductName() {
        return productName;
    }
}

// Renamed from Payment to D3A3.ShopPayment
abstract class ShopPayment {
    abstract void makePayment(double amount);
}

// ==========================================
// POLYMORPHISM IMPLEMENTATION
// ==========================================

class ShopUPIPayment extends ShopPayment {
    @Override
    void makePayment(double amount) {
        System.out.println("Processing UPI payment...");
        System.out.println("Payment of $" + String.format("%.2f", amount) + " successful via UPI.");
    }
}

class ShopCardPayment extends ShopPayment {
    @Override
    void makePayment(double amount) {
        System.out.println("Processing Card transaction...");
        System.out.println("Payment of $" + String.format("%.2f", amount) + " successful via Credit/Debit Card.");
    }
}

class ShopCashPayment extends ShopPayment {
    @Override
    void makePayment(double amount) {
        System.out.println("Collecting Cash...");
        System.out.println("Payment of $" + String.format("%.2f", amount) + " received in Cash.");
    }
}

// ==========================================
// CART LOGIC
// ==========================================
class ShopCart {
    private List<ShopProduct> cartItems;

    public ShopCart() {
        this.cartItems = new ArrayList<>();
    }

    public void addProduct(ShopProduct p) {
        cartItems.add(p);
        System.out.println(p.getProductName() + " added to cart.");
    }

    public void checkout() {
        double rawTotal = 0;
        for (ShopProduct p : cartItems) {
            rawTotal += p.getPrice();
        }

        // Bonus: Discount Logic (10% off if total > 1000)
        double discount = (rawTotal > 1000) ? rawTotal * 0.10 : 0;
        double taxAmount = (rawTotal - discount) * 0.05;
        double finalBill = (rawTotal - discount) + taxAmount;

        System.out.println("\n----------- BILL SUMMARY -----------");
        for (ShopProduct p : cartItems) {
            System.out.println(String.format("%-20s $%.2f", p.getProductName(), p.getPrice()));
        }
        System.out.println("------------------------------------");
        System.out.println("Total Payable:  $" + String.format("%.2f", finalBill));
        System.out.println("====================================\n");

        selectPaymentMethod(finalBill);
    }

    private void selectPaymentMethod(double amount) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Select Payment Method: 1. UPI | 2. Card | 3. Cash");
        int choice = sc.nextInt();

        ShopPayment paymentMethod;

        switch (choice) {
            case 1: paymentMethod = new ShopUPIPayment(); break;
            case 2: paymentMethod = new ShopCardPayment(); break;
            default: paymentMethod = new ShopCashPayment(); break;
        }

        paymentMethod.makePayment(amount);
    }
}

