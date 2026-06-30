import java.util.Scanner;

class Student{
    int id;
    String name;

    void getData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ID: ");
        id = sc.nextInt();

        System.out.print("Enter Name: ");
        name = sc.next();
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }

    public static void main(String args[]) {
        Student s = new Student();
        s.getData();
        s.display();
    }
}