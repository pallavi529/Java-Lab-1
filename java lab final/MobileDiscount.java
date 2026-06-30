class Mobile {

    String model;
    double price;

    Mobile(String model, double price) {
        this.model = model;
        this.price = price;
    }
}

public class MobileDiscount {

    static void applyDiscount(Mobile m) {

        m.price = m.price - (m.price * 10 / 100);

    }

    public static void main(String[] args) {

        Mobile m = new Mobile("Samsung", 30000);

        applyDiscount(m);

        System.out.println("Model : " + m.model);
        System.out.println("Price After Discount : " + m.price);

    }
}