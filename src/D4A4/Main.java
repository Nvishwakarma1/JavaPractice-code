package D4A4;

interface Payment {
    void pay(double amount);
}

abstract class OnlinePayment implements Payment {
    void generateReceipt() {
        System.out.println("Receipt generated successfully");
    }
}

class CreditCardPayment extends OnlinePayment {
    @Override
    public void pay(double amount) {
        System.out.println("Payment of " + amount + " done using Credit Card");
        // abstract parent class method ka re-use
        generateReceipt();
    }
}

class UPIPayment extends OnlinePayment {
    @Override
    public void pay(double amount) {
        System.out.println("Payment of " + amount + " done using UPI");
        // abstract parent class method ka re-use
        generateReceipt();
    }
}

public class Main {
    public static void main(String[] args) {
        Payment upi = new CreditCardPayment();  //upcasting
        upi.pay(2000.0);
    }
}
