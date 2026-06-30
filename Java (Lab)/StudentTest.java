class Student {
    int id;
    String name;

    Student(int i, String n) {
        id = i;
        name = n;
    }
}

public class StudentTest {

    static Student createStudent() {
        return new Student(1, "Kiran");
    }

    public static void main(String[] args) {

        Student s1 = createStudent();

        System.out.println("ID = " + s1.id);
        System.out.println("Name = " + s1.name);
    }
}