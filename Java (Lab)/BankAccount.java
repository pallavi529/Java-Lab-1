import java.util.Scanner;

class BankAccount {
    String name;
    int accno;
    double balance;

    // Non-parameterized constructor
    BankAccount() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Holder Name: ");
        name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        accno = sc.nextInt();

        System.out.print("Enter Balance: ");
        balance = sc.nextDouble();
    }

    void display() {
        System.out.println("\nAccount Details");
        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accno);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();  // constructor called
        b1.display();
    }
}
