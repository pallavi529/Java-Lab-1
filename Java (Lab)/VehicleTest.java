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

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        v1.start();
        v2.start();
    }
}
