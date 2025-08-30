package com.library1;

public class Book {
    private String title;
    private String author;
    private String isbn;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    @Override
    public String toString() {
        return isbn + "," + title + "," + author;
    }

    public static Book fromString(String line) {
        String[] parts = line.split(",");
        return new Book(parts[1], parts[2], parts[0]);
    }

	public Object getIsbn1() {
		// TODO Auto-generated method stub
		return null;
	}
}
