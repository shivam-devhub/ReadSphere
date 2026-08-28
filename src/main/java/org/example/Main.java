package org.example;

import org.example.dao.BookDAO;
import org.example.model.Book;
import org.example.util.DBConnection;
import java.util.List;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        BookDAO bookDAO = new BookDAO();

        while (true) {

            System.out.println("\n===== ReadSphere =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();

                    System.out.print("Enter category: ");
                    String category = scanner.nextLine();

                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();

                    System.out.print("Enter quantity: ");
                    int quantity = scanner.nextInt();

                    Book book = new Book(
                            0,
                            title,
                            author,
                            category,
                            isbn,
                            quantity,
                            quantity
                    );

                    boolean added = bookDAO.addBook(book);

                    if (added) {
                        System.out.println("Book added successfully!");
                    } else {
                        System.out.println("Failed to add book!");
                    }

                    break;

                case 2:

                    List<Book> books = bookDAO.getAllBooks();

                    System.out.println("\n===== All Books =====");

                    if (books.isEmpty()) {
                        System.out.println("No books found.");
                    } else {
                        for (Book b : books) {
                            System.out.println(b);
                        }
                    }

                    break;

                case 3:

                    System.out.println("Thank you for using ReadSphere!");
                    scanner.close();
                    return;

                default:

                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}