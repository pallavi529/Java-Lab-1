class Employee {

    void work() {
        System.out.println("Employee Working");
    }

}

class Manager extends Employee {

    void work() {
        System.out.println("Manager Managing");
    }

}

class Developer extends Employee {

    void work() {
        System.out.println("Developer Coding");
    }

}

public class EmployeeDemo {

    public static void main(String[] args) {

        Employee e;

        e = new Manager();
        e.work();

        e = new Developer();
        e.work();

    }

}