import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b, choice;

        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        System.out.println("1.Addition");
        System.out.println("2.Subtraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");

        System.out.print("Enter choice: ");
        choice = sc.nextInt();

        switch(choice) {
            case 1 -> System.out.println("Result = " + (a + b));
            case 2 -> System.out.println("Result = " + (a - b));
            case 3 -> System.out.println("Result = " + (a * b));
            case 4 -> System.out.println("Result = " + (a / b));
            default -> System.out.println("Invalid choice");
        }
    }
}