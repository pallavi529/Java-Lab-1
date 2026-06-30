class CompanyEmployee {
    void work() {
        System.out.println("Employee Working");
    }
}

class Manager extends CompanyEmployee {
    void work() {
        System.out.println("Manager Managing Team");
    }
}

class Developer extends CompanyEmployee {
    void work() {
        System.out.println("Developer Writing Code");
    }
}

public class EmployeePolyTest {

    public static void main(String[] args) {

        CompanyEmployee e1 = new Manager();
        CompanyEmployee e2 = new Developer();

        e1.work();
        e2.work();
    }
}