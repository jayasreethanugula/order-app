package com.jayasree.orderapp.service;

import java.util.List;
import com.jayasree.orderapp.entity.Order;

public interface OrderService {

    // Save order
    Order saveOrder(Order order);

    // Get all orders
    List<Order> getAllOrders();
}