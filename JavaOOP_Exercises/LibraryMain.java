// 11. Library example
import java.util.*;
class Library {
    private List<String> books = new ArrayList<>();
    public void addBook(String book) { books.add(book); }
    public void removeBook(String book) { books.remove(book); }
}
public class LibraryMain {
    public static void main(String[] args) {
        Library l = new Library();
        l.addBook("Book A");
        l.addBook("Book B");
        l.removeBook("Book A");
    }
}
