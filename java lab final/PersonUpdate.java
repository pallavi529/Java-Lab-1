class Person {

    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class PersonUpdate {

    static Person update(Person p) {

        p.age = p.age + 1;

        return p;

    }

    public static void main(String[] args) {

        Person p = new Person("Anjali", 20);

        p = update(p);

        System.out.println("Name : " + p.name);
        System.out.println("Age : " + p.age);

    }
}