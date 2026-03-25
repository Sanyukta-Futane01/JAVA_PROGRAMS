import java.util.ArrayList;

class Book {
    String title, author;
    int isbn;

    Book(String title, String author, int isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    void display() {
        System.out.println(title + " | " + author + " | ISBN: " + isbn);
    }
}

public class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book b) {
        books.add(b);
    }

    void removeBook(int isbn) {
        books.removeIf(book -> book.isbn == isbn);
    }

    void displayBooks() {
        for (Book b : books) {
            b.display();
        }
    }

    public static void main(String[] args) {
        Library lib = new Library();

        lib.addBook(new Book("Java", "James", 101));
        lib.addBook(new Book("Python", "Guido", 102));

        lib.displayBooks();

        System.out.println("After removal:");
        lib.removeBook(101);
        lib.displayBooks();
    }
}