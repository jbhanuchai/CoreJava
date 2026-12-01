package ObjectsAndConstructor;
class Library {
    String[] books = new String[10];
    int count;
    void addBook(String value) {
        if (count < books.length) books[count++] = value;
        else System.out.println("Collection is full.");
    }
    void removeBook(String value) {
        for (int i = 0; i < count; i++) {
            if (books[i].equals(value)) {
                for (int j = i; j < count - 1; j++) books[j] = books[j + 1];
                books[--count] = null;
                return;
            }
        }
        System.out.println("Book not found.");
    }
    void displayBooks() {
        for (int i = 0; i < count; i++) System.out.println(books[i]);
    }
}
public class Q11_Library {
    public static void main(String[] args) {
        Library library = new Library();
        library.addBook("Effective Java");
        library.addBook("Clean Code");
        System.out.println("Available books:");
        library.displayBooks();
        library.removeBook("Clean Code");
        System.out.println("Updated books:");
        library.displayBooks();
    }
}
