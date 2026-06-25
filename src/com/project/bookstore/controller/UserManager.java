package com.project.bookstore.controller;

import java.util.List;

import com.project.bookstore.database.BookDAO;
import com.project.bookstore.database.MembershipDAO;
import com.project.bookstore.database.OrderDAO;
import com.project.bookstore.database.UserDAO;
import com.project.bookstore.model.Book;
import com.project.bookstore.model.Memberships;
import com.project.bookstore.model.Orders;
import com.project.bookstore.model.User;

public class UserManager {
    private UserDAO userDAO;
    private BookDAO bookDAO;
    private OrderDAO orderDAO;
    private MembershipDAO membershipDAO;

    public UserManager() {
        this.userDAO = new UserDAO();
        this.bookDAO = new BookDAO();
        this.orderDAO = new OrderDAO();
        this.membershipDAO = new MembershipDAO();
    }

    public boolean registerUser(User user) {
        return userDAO.addUser(user);
    }    
    
    // Method for user login
    public User loginUser(String username, String password) {
        return userDAO.loginUser(username, password);
    }

    // Method to view all books
    public List<Book> viewBooks() {
        return bookDAO.getAllBooks();
    }

    // Method to get details of a single book
    public Book getBookDetails(int bookId) {
        return bookDAO.getBook(bookId);
    }

    // Method for a user to apply for membership
    public void applyForMembership(Memberships membership) {
        membershipDAO.addMembership(membership);
    }

    // Method to place an order for books
    public void placeOrder(Orders order) {
    	 MembershipDAO membershipDAO = new MembershipDAO();
         boolean isMember = membershipDAO.isUserMember(order.getUserID());
         OrderDAO orderDAO = new OrderDAO();
         orderDAO.addOrder(order, isMember);
     }

    // Method to cancel an order
    public void cancelOrder(int orderId) {
        orderDAO.deleteOrder(orderId);
    }

  }


