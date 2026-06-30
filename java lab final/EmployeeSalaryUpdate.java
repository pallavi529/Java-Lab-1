class Employee {

    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class EmployeeSalaryUpdate {

    static void increaseSalary(Employee e) {

        e.salary = e.salary + (e.salary * 10 / 100);

    }

    public static void main(String[] args) {

        Employee e = new Employee("Rahul", 50000);

        increaseSalary(e);

        System.out.println("Name : " + e.name);
        System.out.println("Updated Salary : " + e.salary);

    }
}