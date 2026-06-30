class Car1{
    String brand;

    // Parameterized constructor
    Car1(String b) {
        brand = b;
    }

    void display() {
        System.out.println("Brand: " + brand);
    }

    public static void main(String[] args) {
        Car1 c1 = new Car1("Honda");
        c1.display();
    }
}
