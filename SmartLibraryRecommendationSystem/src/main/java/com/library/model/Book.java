package com.library.model;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private String genre;
    private boolean available;

    public Book(){}

    public Book(String title,String author,String genre,boolean available)
    {
        this.title=title;
        this.author=author;
        this.genre=genre;
        this.available=available;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public boolean isAvailable() {
        return available;
    }
}