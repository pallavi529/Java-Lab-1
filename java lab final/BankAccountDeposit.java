class BankAccount {

    int accountNo;
    double balance;

    BankAccount(int accountNo, double balance) {
        this.accountNo = accountNo;
        this.balance = balance;
    }
}

public class BankAccountDeposit {

    static void deposit(BankAccount b, double amount) {

        b.balance = b.balance + amount;

    }

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(101, 10000);

        deposit(b1, 5000);

        System.out.println("Account Number : " + b1.accountNo);
        System.out.println("Balance : " + b1.balance);

    }
}