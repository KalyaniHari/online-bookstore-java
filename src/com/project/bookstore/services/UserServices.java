package com.project.bookstore.services;

import com.project.bookstore.model.User;

public interface UserServices {
    void registerUser(User user);
    User loginUser(String username, String password);
    User getUser(int userId);
    void updateUser(User user);
    void deleteUser(int userId);
  
}

