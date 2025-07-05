package Interface;

public class BookDriver {
    public static void main(String[] args) {
        // Book b = new  Book();
        BookEditor e = new BookEditor();
        e. read();
        e. editBook();
        e. checkAutherDetails();
        e. summary();
    }
}
