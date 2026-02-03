abstract class Vehicle {
    abstract void start();
}

class Car extends Vehicle {
    void start() {
        System.out.println("Car starts with a key.");
    }
}

class Bike extends Vehicle {
    void start() {
        System.out.println("Bike starts with a kick.");
    }
}

public class A2abstraction {
    public static void main(String[] args) {
        Vehicle myCar = new Car();
        myCar.start();

        Vehicle myBike = new Bike();
        myBike.start();
    }
}

