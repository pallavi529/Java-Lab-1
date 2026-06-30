class Laptop {
    String brand;
    int price;

    // Constructor to initialize values
    Laptop(String b, int p) {
        brand = b;
        price = p;
    }

    // Copy constructor
    Laptop(Laptop l) {
        brand = l.brand;
        price = l.price;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {

        Laptop l1 = new Laptop("Dell", 70000); // original object
        Laptop l2 = new Laptop(l1);            // copied object

        System.out.println("Original Laptop");
        l1.display();

        System.out.println("Copied Laptop");
        l2.display();
    }
}

