package com.library.service;

import com.library.dao.BookDAO;
import com.library.model.Book;

import java.util.*;
import java.util.stream.Collectors;

public class RecommendationService {

    private BookDAO bookDAO = new BookDAO();

    public void recommendBooksByGenre(String genre) {

        List<Book> books = bookDAO.getAllBooks();

        List<Book> recommended = books.stream()
                .filter(book -> book.getGenre().equalsIgnoreCase(genre))
                .sorted(Comparator.comparing(Book::getTitle))
                .collect(Collectors.toList());

        if (recommended.isEmpty()) {
            System.out.println("No recommendations found.");
            return;
        }

        System.out.println("\nRecommended Books:");

        for (Book b : recommended) {
            System.out.println(b.getTitle() + " | " + b.getAuthor());
        }
    }

    public void recommendTopBooks() {

        List<Book> books = bookDAO.getAllBooks();

        List<Book> sortedBooks = books.stream()
                .sorted(Comparator.comparing(Book::getGenre))
                .limit(5)
                .collect(Collectors.toList());

        System.out.println("\nTop Library Picks:");

        for (Book b : sortedBooks) {
            System.out.println(b.getTitle() + " - " + b.getAuthor());
        }
    }

}