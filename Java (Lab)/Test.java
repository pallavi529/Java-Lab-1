class Test {

    // Method 1
    void display(int a) {
        System.out.println("Number: " + a);
    }

    // Method 2
    void display(String b) {
        System.out.println("Text: " + b);
    }

    public static void main(String[] args) {

        Test obj = new Test();

        obj.display(10);        // calls int method
        obj.display("Hello");   // calls String method
    }
}