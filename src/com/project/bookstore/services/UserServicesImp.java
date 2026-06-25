package com.project.bookstore.services;

import com.project.bookstore.model.User;
import com.project.bookstore.database.UserDAO;

public class UserServicesImp implements UserServices {
    private UserDAO userDAO;

    public UserServicesImp() {
        this.userDAO = new UserDAO();
    }

    @Override
    public void registerUser(User user) {
        if (user != null && user.getUsername() != null && !user.getUsername().isEmpty()) {
            User existingUser = userDAO.getUserByUsername(user.getUsername());
            if (existingUser == null) {
                userDAO.addUser(user);
            } else {
                System.out.println("Username already exists.");
            }
        } else {
            System.out.println("User information is incomplete.");
        }
    }

    @Override
    public User loginUser(String username, String password) {
        if (username != null && !username.isEmpty() && password != null && !password.isEmpty()) {
            User user = userDAO.getUserByUsername(username);
            if (user != null && user.getPassword().equals(password)) {
                return user;
            } else {
                System.out.println("Invalid username or password.");
            }
        } else {
            System.out.println("Username and password must not be empty.");
        }
        return null;
    }

    @Override
    public User getUser(int userId) {
        return userDAO.getUser(userId);
    }

    @Override
    public void updateUser(User user) {
        if (user != null && user.getUserID() > 0) {
            User existingUser = userDAO.getUser(user.getUserID());
            if (existingUser != null) {
                userDAO.updateUser(user);
            } else {
                System.out.println("User not found with ID: " + user.getUserID());
            }
        } else {
            System.out.println("User information is incomplete.");
        }
    }

    @Override
    public void deleteUser(int userId) {
        User existingUser = userDAO.getUser(userId);
        if (existingUser != null) {
            userDAO.deleteUser(userId);
        } else {
            System.out.println("User not found with ID: " + userId);
        }
    }


