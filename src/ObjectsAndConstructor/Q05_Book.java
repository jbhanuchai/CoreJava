package ObjectsAndConstructor;
class Book {
    String title;
    String author;
    String isbn;
    static Book[] books = new Book[10];
    static int count = 0;
    Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }
    static void addBook(Book book) {
        if (count < books.length) {
            books[count] = book;
            count++;
            System.out.println(book.title + " added successfully.");
        } else {
            System.out.println("Book collection is full.");
        }
    }
    static void removeBook(String isbn) {
        for (int i = 0; i < count; i++) {
            if (books[i].isbn.equals(isbn)) {
                System.out.println(books[i].title + " removed successfully.");
                for (int j = i; j < count - 1; j++) {
                    books[j] = books[j + 1];
                }
                count--;
                books[count] = null;
                return;
            }
        }
        System.out.println("Book not found.");
    }
    static void displayBooks() {
        for (int i = 0; i < count; i++) {
            System.out.println("Title: " + books[i].title);
            System.out.println("Author: " + books[i].author);
            System.out.println("ISBN: " + books[i].isbn);
        }
    }
}
public class Q05_Book {
    public static void main(String[] args) {
        Book b1 = new Book("Effective Java", "Joshua Bloch", "101");
        Book b2 = new Book("Clean Code", "Robert Martin", "102");
        Book.addBook(b1);
        Book.addBook(b2);
        System.out.println("Available books:");
        Book.displayBooks();
        Book.removeBook("101");
        System.out.println("Updated book collection:");
        Book.displayBooks();
    }
}