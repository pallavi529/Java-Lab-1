class LibraryBook {
    String title;

    LibraryBook(String t) {
        title = t;
    }
}

class Library {

    LibraryBook modifyBook(LibraryBook b) {
        b.title = "Java Programming";
        return b;
    }
}

public class LibraryTest {

    public static void main(String[] args) {

        LibraryBook b1 = new LibraryBook("C Programming");

        Library l = new Library();

        b1 = l.modifyBook(b1);

        System.out.println("Updated Title = " + b1.title);
    }
}