package com.project.bookstore.database;

import java.sql.Connection;

public class DatabaseConnectionTest {
    public static void main(String[] args) {
        // Try to get a connection using the DatabaseConnection class
        try (Connection connection = DatabaseConnection.getConnection()) {
            // If the connection is not null, print a success message
            if (connection != null) {
                System.out.println("Connection successful!");
            }
        } catch (Exception e) {
            // If there's an exception, print the stack trace
            e.printStackTrace();
        }
    }
}
