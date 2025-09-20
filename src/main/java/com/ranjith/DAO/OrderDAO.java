package com.ranjith.DAO;

import java.util.List;

import com.ranjith.beans.Order;
import com.ranjith.beans.OrderDetail;

public interface OrderDAO {
	
	
	int createOrder(Order order); // Place new order, return orderId

	boolean addOrderDetail(OrderDetail detail); // Add product to order

	Order getOrderById(int orderId); // Get order summary

	List<Order> getOrdersByUserId(int userId); // Get all orders of a user

	List<Order> getAllOrders(); // For admin: view all orders

	boolean updateOrderStatus(int orderId, String status); // Update order status

	List<OrderDetail> getOrderDetails(int orderId); // Fetch line items for order
}
