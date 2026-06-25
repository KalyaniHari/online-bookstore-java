package com.project.bookstore.model;

public class User {
    private int userID;
    private String username;
    private String password;
    private String email;
    private boolean isMember;

    // Constructor
    public User(int userID, String username, String password, String email, boolean isMember) {
        this.userID = userID;
        this.username = username;
        this.password = password;
        this.email = email;
        this.isMember = isMember;
    }

    // Getters
    public int getUserID() {
        return userID;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public boolean isMember() {
        return isMember;
    }

    // Setters
    public void setUserID(int userID) {
        this.userID = userID;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMember(boolean isMember) {
        this.isMember = isMember;
    }
}
