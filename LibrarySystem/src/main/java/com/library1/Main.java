package com.library1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        manager.loadBooks();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add Book\n2. View All Books\n3. Remove Book by ISBN\n4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();
                    manager.addBook(new Book(title, author, isbn));
                    break;
                case 2:
                    manager.viewAllBooks();
                    break;
                case 3:
                    System.out.print("Enter ISBN to remove: ");
                    String remIsbn = sc.nextLine();
                    manager.removeBookByIsbn(remIsbn);
                    break;
                case 4:
                    manager.saveBooks();
                    System.out.println("Exiting and saving data...");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 4);

        sc.close();
    }
}
