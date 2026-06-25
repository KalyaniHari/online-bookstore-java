package com.project.bookstore.services;

import com.project.bookstore.model.Book;
import java.util.List;

	public interface BookServices {
	    void addBook(Book book);
	    Book getBook(int bookId);
	    List<Book> getAllBooks();
	    void updateBook(Book book);
	    void deleteBook(int bookId);
	}