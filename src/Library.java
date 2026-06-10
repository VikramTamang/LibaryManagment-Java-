import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {

        if (searchBook(book.getId()) != null) {
            System.out.println("Book ID already exists!");
            return;
        }

        books.add(book);
        System.out.println("Book Added Successfully.");
    }

    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }
    }

    public Book searchBook(int id) {

        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public void updateBook(int id, String newTitle, String newAuthor) {

        Book book = searchBook(id);

        if (book != null) {
            book.setTitle(newTitle);
            book.setAuthor(newAuthor);
            System.out.println("Book Updated Successfully.");
        } else {
            System.out.println("Book Not Found.");
        }
    }

    public void deleteBook(int id) {

        Book book = searchBook(id);

        if (book != null) {
            books.remove(book);
            System.out.println("Book Deleted Successfully.");
        } else {
            System.out.println("Book Not Found.");
        }
    }

    public void borrowBook(int id) {

        Book book = searchBook(id);

        if (book != null) {
            if (book.isAvailable()) {
                book.setAvailable(false);
                System.out.println("Book Borrowed Successfully.");
            } else {
                System.out.println("Book is already borrowed.");
            }
        } else {
            System.out.println("Book Not Found.");
        }
    }

    public void returnBook(int id) {

        Book book = searchBook(id);

        if (book != null) {
            if (!book.isAvailable()) {
                book.setAvailable(true);
                System.out.println("Book Returned Successfully.");
            } else {
                System.out.println("Book was not borrowed.");
            }
        } else {
            System.out.println("Book Not Found.");
        }
    }
}