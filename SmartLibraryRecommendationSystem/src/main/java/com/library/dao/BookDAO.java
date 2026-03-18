package com.library.dao;

import com.library.model.Book;
import com.library.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public void addBook(Book book)
    {
        try(Connection con= DBConnection.getConnection())
        {
            String sql="INSERT INTO books(title,author,genre,available) VALUES(?,?,?,?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,book.getTitle());
            ps.setString(2,book.getAuthor());
            ps.setString(3,book.getGenre());
            ps.setBoolean(4,true);

            ps.executeUpdate();

            System.out.println("Book Added");

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public List<Book> getAllBooks()
    {
        List<Book> books=new ArrayList<>();

        try(Connection con=DBConnection.getConnection())
        {
            String sql="SELECT * FROM books";

            Statement st=con.createStatement();

            ResultSet rs=st.executeQuery(sql);

            while(rs.next())
            {
                Book book=new Book(
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("genre"),
                        rs.getBoolean("available")
                );

                books.add(book);
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        return books;
    }
}