class BankAccount {
    int accNo;
    double balance;

    BankAccount(int a, double b) {
        accNo = a;
        balance = b;
    }
}

public class BankTest {

    static void deposit(BankAccount b, double amount) {
        b.balance = b.balance + amount;
    }

    public static void main(String[] args) {

        BankAccount obj = new BankAccount(101, 1000);

        deposit(obj, 500);

        System.out.println("Updated Balance = " + obj.balance);
    }
}
    

