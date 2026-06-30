class Car {
    String model;
    double price;

    Car(String m, double p) {
        model = m;
        price = p;
    }
}

public class CarTest {

    static Car createCar() {
        return new Car("Honda City", 1200000);
    }

    public static void main(String[] args) {

        Car c = createCar();

        System.out.println("Model = " + c.model);
        System.out.println("Price = " + c.price);
    }
}