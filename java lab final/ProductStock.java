import java.util.Scanner;

class OutOfStockException extends Exception {

    OutOfStockException(String message) {
        super(message);
    }
}

public class ProductStock {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int stock = 20;

        System.out.print("Available Stock: " + stock);
        System.out.println();

        System.out.print("Enter Quantity Required: ");
        int quantity = sc.nextInt();

        try {

            if (quantity > stock) {
                throw new OutOfStockException("Product Out of Stock.");
            }

            System.out.println("Order Confirmed.");

        }

        catch (OutOfStockException e) {

            System.out.println(e.getMessage());

        }

        sc.close();
    }
}
