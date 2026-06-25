package com.project.bookstore.controller;

import com.project.bookstore.database.BookDAO;
import com.project.bookstore.database.MembershipDAO;
import com.project.bookstore.database.OrderDAO;
import com.project.bookstore.model.Book;
import com.project.bookstore.model.Memberships;

public class AdminManager {
    private BookDAO bookDAO;
    private MembershipDAO membershipDAO;
    private OrderDAO orderDAO;

    public AdminManager() {
        this.bookDAO = new BookDAO();
        this.membershipDAO = new MembershipDAO();
        this.orderDAO = new OrderDAO();
    }

    // Method to add a new book
    public void addBook(Book book) {
        bookDAO.addBook(book);
    }

    // Method to update an existing book
    public void updateBook(Book book) {
        bookDAO.updateBook(book);
    }

    // Method to delete a book
    public void deleteBook(int bookId) {
        bookDAO.deleteBook(bookId);
    }

    // Method to approve a membership
    public void approveMembership(int membershipId) {
        Memberships membership = membershipDAO.getMembership(membershipId);
        // Logic to approve the membership
        if (membership != null) {
            // Set the membership status to 'Approved'
            membership.setStatus("Approved");
            
            // Update the membership in the database
            membershipDAO.updateMembership(membership);
        } else {
            // Handle the case where the membership is not found
            System.out.println("Membership not found.");
        }
    }

    // Method to cancel an order
    public void cancelOrder(int orderId) {
        orderDAO.deleteOrder(orderId);
    }
}
