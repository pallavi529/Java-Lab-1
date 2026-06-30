import java.util.Scanner;

public class BankValidation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();

        System.out.print("Enter Withdrawal Amount: ");
        double amount = sc.nextDouble();

        try {

            if(amount > balance)
                throw new Exception("Insufficient Balance");

            System.out.println("Withdrawal Successful");

        }

        catch(Exception e) {

            System.out.println(e.getMessage());

        }

        sc.close();
    }
}