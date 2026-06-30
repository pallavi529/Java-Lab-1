import java.util.Scanner;

class InsufficientBalanceException extends Exception {

    InsufficientBalanceException(String message) {
        super(message);
    }
}

public class CustomBank {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Balance: ");
        double balance = sc.nextDouble();

        System.out.print("Enter Withdrawal Amount: ");
        double amount = sc.nextDouble();

        try {

            if (amount > balance) {
                throw new InsufficientBalanceException("Insufficient Balance.");
            }

            System.out.println("Withdrawal Successful.");

        }

        catch (InsufficientBalanceException e) {

            System.out.println(e.getMessage());

        }

        sc.close();
    }
}