
    
class Book {
    String title;
    String author;

    Book(String t, String a) {
        title = t;
        author = a;
    }
}

public class book1 {

    static void printBook(Book b) {
        System.out.println("Title = " + b.title);
        System.out.println("Author = " + b.author);
    }

    public static void main(String[] args) {

        Book b1 = new Book("Java", "James Gosling");

        printBook(b1);
    }
}
