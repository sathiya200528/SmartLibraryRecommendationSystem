package com.library.service;

import com.library.dao.BookDAO;
import com.library.dao.BorrowDAO;
import com.library.model.Book;

import java.util.List;

public class LibraryService {

    private BookDAO bookDAO=new BookDAO();
    private BorrowDAO borrowDAO=new BorrowDAO();

    public void addBook(String title,String author,String genre)
    {
        Book book=new Book(title,author,genre,true);
        bookDAO.addBook(book);
    }

    public void showBooks()
    {
        List<Book> books=bookDAO.getAllBooks();

        for(Book b:books)
        {
            System.out.println(b.getTitle()+" | "+b.getAuthor()+" | "+b.getGenre());
        }
    }

    public void borrowBook(int userId,int bookId)
    {
        borrowDAO.borrowBook(userId,bookId);
    }
}