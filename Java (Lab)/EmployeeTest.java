class Employee {
    String name;
    double salary;

    Employee(String n, double s) {
        name = n;
        salary = s;
    }
}

public class EmployeeTest {

    static void increaseSalary(Employee e) {
        e.salary = e.salary + (e.salary * 0.10);
    }

    public static void main(String[] args) {

        Employee emp = new Employee("Rahul", 50000);

        increaseSalary(emp);

        System.out.println("Updated Salary = " + emp.salary);
    }
}
