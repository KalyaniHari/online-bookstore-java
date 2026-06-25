package com.project.bookstore.database;

import com.project.bookstore.model.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {
    private Connection connection;

    public BookDAO() {
        // Initialize database connection
        connection = DatabaseConnection.getConnection();
    }

    public void addBook(Book book) {
        // SQL query to insert a new book into the books table
        String sql = "INSERT INTO books (BookTitle, Author, Price(in $), ISBN, StockQty) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, book.getTitle());
            statement.setString(2, book.getAuthor());
            statement.setDouble(3, book.getPrice());
            statement.setString(4, book.getISBN());
            statement.setInt(5, book.getStockQuantity());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

 // Method to retrieve a single book by its ID
    public Book getBook(int bookId) {
        String sql = "SELECT * FROM Books WHERE BookID = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, bookId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return new Book(
                    resultSet.getInt("BookID"),
                    resultSet.getString("Title"),
                    resultSet.getString("Author"),
                    resultSet.getDouble("Price"),
                    resultSet.getString("ISBN"),
                    resultSet.getInt("StockQuantity")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
 // Method to retrieve all books for display
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM Books";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                books.add(new Book(
                    resultSet.getInt("BookID"),
                    resultSet.getString("Title"),
                    resultSet.getString("Author"),
                    resultSet.getDouble("Price"),
                    resultSet.getString("ISBN"),
                    resultSet.getInt("StockQuantity")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }
    public void updateBook(Book book) {
        // SQL query to update an existing book
        String sql = "UPDATE books SET BookTitle = ?, Author = ?, Price (in $) = ?, ISBN = ?, StockQty = ? WHERE BookID = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, book.getTitle());
            statement.setString(2, book.getAuthor());
            statement.setDouble(3, book.getPrice());
            statement.setString(4, book.getISBN());
            statement.setInt(5, book.getStockQuantity());
            statement.setInt(6, book.getBookID());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void deleteBook(int bookId) {
        // SQL query to delete a book
        String sql = "DELETE FROM books WHERE BookID = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, bookId);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
