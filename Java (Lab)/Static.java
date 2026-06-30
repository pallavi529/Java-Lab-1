class StaticExample {

    static int count = 0;   // static variable

    StaticExample() {
        count++;            // increment when object is created
    }

    // static method
    static void display() {
        System.out.println("Total objects created: " + count);
    }

    public static void main(String[] args) {

        StaticExample obj1 = new StaticExample();
        StaticExample obj2 = new StaticExample();
        StaticExample obj3 = new StaticExample();

        StaticExample.display();   // calling static method
    }
}