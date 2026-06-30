class Bank {
    double getInterestRate() {
        return 5;
    }
}

class SBI extends Bank {
    double getInterestRate() {
        return 6.5;
    }
}

class HDFC extends Bank {
    double getInterestRate() {
        return 7;
    }
}

public class InterestTest{

    public static void main(String[] args) {

        SBI s = new SBI();
        HDFC h = new HDFC();

        System.out.println("SBI Rate = " + s.getInterestRate());
        System.out.println("HDFC Rate = " + h.getInterestRate());
    }
}
