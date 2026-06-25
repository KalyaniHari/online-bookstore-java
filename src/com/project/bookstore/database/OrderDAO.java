package com.project.bookstore.database;

import com.project.bookstore.model.Orders;
import java.sql.*;

public class OrderDAO {
    private Connection connection;

    public OrderDAO() {
        // Initialize database connection
        connection = DatabaseConnection.getConnection();
    }

    public void addOrder(Orders order, boolean isMember) {
        try {
            String sql = "INSERT INTO orders (orderID, userID, orderDate, totalPrice) VALUES (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, order.getOrderID());
            statement.setInt(2, order.getUserID());
            statement.setDate(3, new java.sql.Date(order.getOrderDate().getTime()));
            
            // Apply a 10% discount if the user is a member
            double totalPrice = isMember ? order.getTotalPrice() * 0.9 : order.getTotalPrice();
            statement.setDouble(4, totalPrice);

            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public Orders getOrder(int orderId) {
        // SQL query to retrieve an order by its ID
        String sql = "SELECT * FROM Orders WHERE OrderID = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, orderId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return new Orders(
                    resultSet.getInt("OrderID"),
                    resultSet.getInt("UserID"),
                    resultSet.getTimestamp("OrderDate"),
                    resultSet.getDouble("TotalPrice")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateOrder(Orders order) {
        // SQL query to update an existing order
        String sql = "UPDATE Orders SET UserID = ?, TotalPrice = ? WHERE OrderID = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, order.getUserID());
            statement.setDouble(2, order.getTotalPrice());
            statement.setInt(3, order.getOrderID());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteOrder(int orderId) {
        // SQL query to delete an order
        String sql = "DELETE FROM Orders WHERE OrderID = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, orderId);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
