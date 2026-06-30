class Employee {
    int empId;
    String name;
    double salary;

    Employee(int i, String n, double s) {
        empId = i;
        name = n;
        salary = s;
    }
}

public class main1{

    static void display(Employee e) {
        System.out.println("Employee ID = " + e.empId);
        System.out.println("Name = " + e.name);
        System.out.println("Salary = " + e.salary);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Aman", 45000);

        display(e1);
    }
}
