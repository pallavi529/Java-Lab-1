class Vehicle {
    void start() {
        System.out.println("Vehicle Starts");
    }
}

class Car extends Vehicle {
    void start() {
        System.out.println("Car Starts with Key");
    }
}

class Bike extends Vehicle {
    void start() {
        System.out.println("Bike Starts with Kick");
    }
}

public class VehicleDemo {

    public static void main(String[] args) {

        Vehicle v;

        v = new Car();
        v.start();

        v = new Bike();
        v.start();
    }
}