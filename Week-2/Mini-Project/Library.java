
package miniproject;

import java.util.ArrayList;

public class Library {

    // Store books in an ArrayList
    private ArrayList<Book> books = new ArrayList<>();

    // Add a book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Borrow a book
    public void borrowBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {

                if (book.isAvailable()) {
                    book.setAvailable(false);
                    System.out.println("Book borrowed successfully!");
                } else {
                    System.out.println("Book is not available!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Return a book
    public void returnBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {

                if (!book.isAvailable()) {
                    book.setAvailable(true);
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book was not borrowed!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Display all books
    public void displayBooks() {

        System.out.println("\nLibrary Books:");

        for (Book book : books) {
            book.displayBook();
            System.out.println("----------------");
        }
    }
}
