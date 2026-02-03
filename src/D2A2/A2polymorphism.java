class Payment {
    void pay() {
        System.out.println("Processing payment...");
    }
}

class CashPayment extends Payment {
    @Override
    void pay() {
        System.out.println("Payment successful via Cash.");
    }
}

class CardPayment extends Payment {
    @Override
    void pay() {
        System.out.println("Payment successful via Card.");
    }
}

public class A2polymorphism {
    public static void main(String[] args) {
        Payment p1 = new CashPayment();
        p1.pay();

        Payment p2 = new CardPayment();
        p2.pay();
    }
}