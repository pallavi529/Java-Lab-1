class Car {
    String brand;

    // Default constructor
    Car() {
        brand = "Toyota";
    }

    void display() {
        System.out.println("Brand: " + brand);
    }

    public static void main(String[] args) {
        Car c1 = new Car();
        c1.display();
    }
}