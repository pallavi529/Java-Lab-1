class Bank {
    double getInterestRate() {
        return 0;
    }
}

class SBI extends Bank {
    double getInterestRate() {
        return 7.5;
    }
}

class HDFC extends Bank {
    double getInterestRate() {
        return 8.2;
    }
}

class ICICI extends Bank {
    double getInterestRate() {
        return 8.8;
    }
}

public class BankDemo {

    public static void main(String[] args) {

        SBI s = new SBI();
        HDFC h = new HDFC();
        ICICI i = new ICICI();

        System.out.println("SBI Interest = " + s.getInterestRate());
        System.out.println("HDFC Interest = " + h.getInterestRate());
        System.out.println("ICICI Interest = " + i.getInterestRate());
    }
}