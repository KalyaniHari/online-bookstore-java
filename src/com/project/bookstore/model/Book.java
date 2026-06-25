package com.project.bookstore.model;

public class Book {
    private int bookID;
    private String title;
    private String author;
    private double price;
    private String ISBN;
    private int stockQuantity;

    // Constructor
    public Book(int bookID, String title, String author, double price, String ISBN, int stockQuantity) {
  
    	this.bookID = bookID; 
        this.title = title;
        this.author = author;
        this.price = price;
        this.ISBN = ISBN;
        this.stockQuantity = stockQuantity;
    }

    // Getters
    public int getBookID() {
        return bookID;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public String getISBN() {
        return ISBN;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    // Setters
    public void setBookID(int bookID) {
        this.bookID = bookID;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
}
