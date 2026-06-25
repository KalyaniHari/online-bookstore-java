package com.project.bookstore.services;

import com.project.bookstore.model.Book;
import com.project.bookstore.database.BookDAO;
import java.util.List;

public class BookServicesImp implements BookServices {
    private BookDAO bookDAO;

    public BookServicesImp() {
        this.bookDAO = new BookDAO();
    }

    @Override
    public void addBook(Book book) {
        if (book != null && book.getISBN() != null && !book.getISBN().isEmpty()) {
            Book existingBook = bookDAO.getBookByISBN(book.getISBN());
            if (existingBook == null) {
                bookDAO.addBook(book);
            } else {
                System.out.println("A book with this ISBN already exists.");
            }
        } else {
            System.out.println("Book information is incomplete.");
        }
    }

    @Override
    public Book getBook(int bookId) {
        return bookDAO.getBook(bookId);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookDAO.getAllBooks();
    }

    @Override
    public void updateBook(Book book) {
        if (book != null && book.getBookID() > 0) {
            Book existingBook = bookDAO.getBook(book.getBookID());
            if (existingBook != null) {
                bookDAO.updateBook(book);
            } else {
                System.out.println("Book not found with ID: " + book.getBookID());
            }
        } else {
            System.out.println("Book information is incomplete.");
        }
    }

    @Override
    public void deleteBook(int bookId) {
        Book existingBook = bookDAO.getBook(bookId);
        if (existingBook != null) {
            bookDAO.deleteBook(bookId);
        } else {
            System.out.println("Book not found with ID: " + bookId);
        }
    }
}


