package com.dao;

import java.sql.*;
import java.util.*;
import com.dto.Book;
import com.library.util.DBConnection;

public class BookDAO {

    public void addBook(Book book) {
        String sql = "INSERT INTO books(id, name, author) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, book.getId());
            ps.setString(2, book.getName());
            ps.setString(3, book.getAuthor());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public boolean removeBook(int id) {
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public List<Book> viewBooks() {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT id, name, author FROM books";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Book(rs.getInt("id"), rs.getString("name"), rs.getString("author")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean borrowBook(int id) {
        return removeBook(id);
    }

    public void returnBook(Book book) {
        addBook(book);
    }
}
