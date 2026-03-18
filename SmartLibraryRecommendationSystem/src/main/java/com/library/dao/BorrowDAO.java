package com.library.dao;

import com.library.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

public class BorrowDAO {

    public void borrowBook(int userId,int bookId)
    {
        try(Connection con= DBConnection.getConnection())
        {
            String sql="INSERT INTO borrow_history(user_id,book_id,borrow_date) VALUES(?,?,?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,userId);
            ps.setInt(2,bookId);
            ps.setDate(3, java.sql.Date.valueOf(LocalDate.now()));

            ps.executeUpdate();

            System.out.println("Book Borrowed Successfully");

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}