import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Title1","author1",2024);
        Book b2 = new Book("Title2","author2",2020);
        Book b3 = new Book("Title3","author3",1971);
        ArrayList<Book> books = new ArrayList<Book>();
        books.add(b1);
        books.add(b2);
        books.add(b3);
        for (Book book : books) {
            System.out.println(book);
        }
    }
}