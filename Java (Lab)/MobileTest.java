class Mobile {
    String model;
    double price;

    Mobile(String m, double p) {
        model = m;
        price = p;
    }
}

public class MobileTest {

    static void applyDiscount(Mobile m) {
        m.price = m.price - (m.price * 0.20);
    }

    public static void main(String[] args) {

        Mobile mob = new Mobile("Samsung", 30000);

        applyDiscount(mob);

        System.out.println("Discounted Price = " + mob.price);
    }
}