package com.library1;

import java.io.*;
import java.util.*;

public class LibraryManager {
    private List<Book> books = new ArrayList<>();
    private final String fileName = "books.txt";

    public void loadBooks() {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                books.add(Book.fromString(line));
            }
        } catch (IOException e) {
            System.out.println("No previous data found.");
        }
    }

    public void saveBooks() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Book b : books) {
                writer.write(b.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Failed to save books.");
        }
    }

    public void addBook(Book b) {
        books.add(b);
    }

    public void removeBookByIsbn(String isbn) {
        boolean removed = books.removeIf(book -> isbn.equals(book.getIsbn()));
        if (removed) {
            System.out.println("Book removed successfully.");
        } else {
            System.out.println("Book not found.");
        }
    }

    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books found.");
        } else {
            for (Book b : books) {
                System.out.println("ISBN: " + b.getIsbn() + ", Title: " + b.getTitle() + ", Author: " + b.getAuthor());
            }
        }
    }
}
