
package assignment;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Library {

    ArrayList<Book> books = new ArrayList<Book>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            for (Book book : books) {
                book.displayBook();
            }
        }
    }

    public void saveBooks() {
        try {
            BufferedWriter writer = new BufferedWriter(
                    new FileWriter("books.txt"));

            for (Book book : books) {
                writer.write(book.bookId + "," +
                        book.bookName + "," + book.author);
                writer.newLine();
            }

            writer.close();
            System.out.println("Books saved to file successfully!");

        } catch (IOException e) {
            System.out.println("Error saving books.");
        }
    }

    public void loadBooks() {
        try {
            File file = new File("books.txt");

            if (file.exists()) {
                BufferedReader reader = new BufferedReader(
                        new FileReader(file));

                String line;

                while ((line = reader.readLine()) != null) {
                    String[] data = line.split(",", 3);

                    if (data.length == 3) {
                        Book book = new Book(
                                Integer.parseInt(data[0]),
                                data[1],
                                data[2]);

                        books.add(book);
                    }
                }

                reader.close();
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading books.");
        }
    }

    public static void main(String[] args) {

        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        library.loadBooks();

        int choice;

        do {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Save Books");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    Book book = new Book(id, name, author);
                    library.addBook(book);
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    library.saveBooks();
                    break;

                case 4:
                    library.saveBooks();
                    System.out.println("Exiting Library System...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
