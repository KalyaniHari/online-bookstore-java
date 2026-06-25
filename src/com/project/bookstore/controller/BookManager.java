package com.project.bookstore.controller;

import com.project.bookstore.database.BookDAO;
import com.project.bookstore.model.Book;

public class BookManager {
    private BookDAO bookDAO;

    public BookManager() {
        bookDAO = new BookDAO();
    }
    
    public Book getBook(int bookId) {
        // Implementation to get a book by ID
        return bookDAO.getBook(bookId);
    }

    public void addBook(Book book) {
        // Implementation to add a book
        bookDAO.addBook(book);
    }

    public void updateBook(Book book) {
        // Implementation to update a book
        bookDAO.updateBook(book);
    }

    public void deleteBook(int bookId) {
        // Implementation to delete a book
        bookDAO.deleteBook(bookId);
    }

    // Method to handle book purchases
    public boolean purchaseBook(int bookId, int quantity) {
        Book book = bookDAO.getBook(bookId);
        if (book != null && book.getStockQuantity() >= quantity) {
            book.setStockQuantity(book.getStockQuantity() - quantity);
            bookDAO.updateBook(book);
            return true; // Purchase successful
        } else {
            return false; // Purchase unsuccessful due to insufficient stock
        }
    }

    // Method to apply early bird discounts
    public void applyEarlyBirdDiscount(int bookId, double discountRate) {
        Book book = bookDAO.getBook(bookId);
        if (book != null) {
            double newPrice = book.getPrice() * (1 - discountRate);
            book.setPrice(newPrice);
            bookDAO.updateBook(book);
        }
    }
}

