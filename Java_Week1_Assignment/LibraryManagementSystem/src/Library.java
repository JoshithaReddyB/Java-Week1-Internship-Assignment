import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;

    //!Constructor
    public Library() {
        books = new ArrayList<>();
    }

    //!Add a new book
    public void addBook(Book book) {

        for (Book b : books) {
            if (b.getBookId() == book.getBookId()) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        books.add(book);
        System.out.println("Book added successfully!");
    }

    //!View all books
    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            book.displayBook();
            System.out.println("--------------------");
        }
    }

    //!Search book by ID
    public void searchBookById(int bookId) {

        for (Book book : books) {
            if (book.getBookId() == bookId) {
                System.out.println("Book found!");
                book.displayBook();
                return;
            }
        }

        System.out.println("Book not found!");
    }

    //!Search book by title
    public void searchBookByTitle(String title) {

        boolean found = false;

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                book.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found!");
        }
    }

    //!Issue a book
    public void issueBook(int bookId, String studentName) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {

                if (book.isAvailable()) {
                    book.issueBook(studentName);
                    System.out.println("Book issued successfully!");
                } else {
                    System.out.println("Book is already issued!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

    //!Return a book
    public void returnBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {

                if (!book.isAvailable()) {
                    book.returnBook();
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("This book was not issued.");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

    //!Remove a book
    public void removeBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {
                books.remove(book);
                System.out.println("Book removed successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

    //!View only available books
    public void viewAvailableBooks() {

        boolean found = false;

        for (Book book : books) {
            if (book.isAvailable()) {
                book.displayBook();
                System.out.println("--------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available books found.");
        }
    }
}
