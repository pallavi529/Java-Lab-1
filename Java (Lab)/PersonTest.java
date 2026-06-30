class Person {
    String name;
    int age;

    Person(String n, int a) {
        name = n;
        age = a;
    }
}

public class PersonTest {

    static Person updatePerson(Person p) {
        p.age = p.age + 1;
        return p;
    }

    public static void main(String[] args) {

        Person p1 = new Person("Anu", 20);

        p1 = updatePerson(p1);

        System.out.println("Name = " + p1.name);
        System.out.println("Age = " + p1.age);
    }
}