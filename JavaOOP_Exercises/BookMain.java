// 5. Book collection example
import java.util.*;

class Book {
    String title, author, isbn;
    public Book(String title, String author, String isbn) {
        this.title = title; this.author = author; this.isbn = isbn;
    }
}
class BookCollection {
    private List<Book> books = new ArrayList<>();
    public void addBook(Book book) { books.add(book); }
    public void removeBook(String isbn) {
        books.removeIf(b -> b.isbn.equals(isbn));
    }
}

public class BookMain {
    public static void main(String[] args) {
        BookCollection library = new BookCollection();
        library.addBook(new Book("Java 101", "John Doe", "12345"));
        library.addBook(new Book("OOP Concepts", "Jane Smith", "67890"));
        library.removeBook("12345");
    }
}
