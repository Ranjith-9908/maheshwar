package com.ranjith.userservlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.sql.*;
import java.math.BigDecimal;
import java.util.List;

import com.ranjith.DAOimpl.CartItemDAOimpl;
import com.ranjith.beans.CartItem;
import com.ranjith.utility.ConnectionDatabase;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		Integer userId = (Integer) session.getAttribute("userId");

		if (userId == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		CartItemDAOimpl cartDao = new CartItemDAOimpl();
		List<CartItem> cart = cartDao.getCartByUserId(userId);

		if (cart == null || cart.isEmpty()) {
			request.setAttribute("error", "Your cart is empty. Please add items to place an order.");
			RequestDispatcher rd = request.getRequestDispatcher("/user-jsp/cart.jsp");
			rd.forward(request, response);
			return;
		}

		Connection conn = null;
		PreparedStatement psOrder = null;
		PreparedStatement psDetail = null;
		ResultSet rs = null;

		try {
			conn = ConnectionDatabase.getconnection();
			conn.setAutoCommit(false);

			// 1. Calculate total from fetched cart items
			BigDecimal total = BigDecimal.ZERO;
			for (CartItem item : cart) {
				total = total.add(item.getPrice().multiply(new BigDecimal(item.getQuantity())));
			}

			// 2. Insert the main order record and get the generated ID
			String orderSQL = "INSERT INTO orders (user_id, total_amount, status) VALUES (?, ?, ?)";
			psOrder = conn.prepareStatement(orderSQL, Statement.RETURN_GENERATED_KEYS);
			psOrder.setInt(1, userId);
			psOrder.setBigDecimal(2, total);
			psOrder.setString(3, "Pending");
			psOrder.executeUpdate();

			rs = psOrder.getGeneratedKeys();
			int orderId = 0;
			if (rs.next()) {
				orderId = rs.getInt(1);
			}

			if (orderId == 0) {
				throw new SQLException("Failed to get order ID after insertion.");
			}

			// 3. Insert all order details using batch
			String detailSQL = "INSERT INTO order_details (order_id, product_id, quantity, price_per_unit) VALUES (?, ?, ?, ?)";
			psDetail = conn.prepareStatement(detailSQL);

			for (CartItem item : cart) {
				psDetail.setInt(1, orderId);
				psDetail.setInt(2, item.getProductId());
				psDetail.setInt(3, item.getQuantity());
				psDetail.setBigDecimal(4, item.getPrice());
				psDetail.addBatch();
			}
            
            // ✅ This is the crucial line you were missing
			psDetail.executeBatch();

			// 4. Clear the user's cart
			cartDao.clearCart(userId);

			// 5. Commit the transaction
			conn.commit();

			// 6. Forward to success page with order details
			request.setAttribute("orderId", orderId);
			request.setAttribute("total", total);
			request.setAttribute("orderItems", cart);
			
			RequestDispatcher rd = request.getRequestDispatcher("/user-jsp/order_success.jsp");
			rd.forward(request, response);

		} catch (Exception e) {
			try {
				if (conn != null) conn.rollback();
			} catch (SQLException ex) {
				// Log rollback failure
			}
			e.printStackTrace();
			request.setAttribute("error", "An error occurred during checkout. Please try again.");
			RequestDispatcher rd = request.getRequestDispatcher("/user-jsp/cart.jsp");
			rd.forward(request, response);
		} finally {
			try {
				if (rs != null) rs.close();
				if (psOrder != null) psOrder.close();
				if (psDetail != null) psDetail.close();
				if (conn != null) conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}