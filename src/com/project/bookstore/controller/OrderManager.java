package com.project.bookstore.controller;

import com.project.bookstore.database.OrderDAO;
import com.project.bookstore.model.Orders;

public class OrderManager {
    private OrderDAO orderDAO;

    public OrderManager() {
        orderDAO = new OrderDAO();
    }

    public void placeOrder(Orders order) {
        // Business logic before placing an order
        // For example, checking if the books are in stock, calculating total price, etc.
        orderDAO.addOrder(order);
    }

    public Orders getOrder(int orderId) {
        // Business logic for retrieving an order
        return orderDAO.getOrder(orderId);
    }

    public void updateOrder(Orders order) {
        // Business logic for updating an order
        orderDAO.updateOrder(order);
    }

    public void cancelOrder(int orderId) {
        // Business logic for canceling an order
        orderDAO.deleteOrder(orderId);
    }
}
