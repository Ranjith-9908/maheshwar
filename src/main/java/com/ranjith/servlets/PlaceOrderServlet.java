package com.ranjith.servlets;

import com.ranjith.beans.OrderDetail;

import com.ranjith.beans.User;
import com.ranjith.utility.ConnectionDatabase;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.*;
import java.util.List;

// Assume CartItem class exists: holds productId and quantity. Replace with your cart structure.
@WebServlet("/PlaceOrderServlet")
public class PlaceOrderServlet extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		if (session == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		User currentUser = (User) session.getAttribute("currentUser");
		if (currentUser == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		// Retrieve cart from session (you must replace this with your actual cart
		// structure)
		// Example: List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
		// Here CartItem has getProductId() and getQuantity()
		@SuppressWarnings("unchecked")
		List<com.ranjith.beans.OrderDetail> cart = (List<com.ranjith.beans.OrderDetail>) session
				.getAttribute("cartForOrder");
		if (cart == null || cart.isEmpty()) {
			response.sendRedirect("cart.jsp?error=empty");
			return;
		}

		Connection con = null;
		try {
			con = ConnectionDatabase.getconnection();
			con.setAutoCommit(false); // begin transaction

			// 1) compute total
			BigDecimal total = BigDecimal.ZERO;
			for (OrderDetail ci : cart) {
				total = total.add(ci.getPricePerUnit().multiply(new BigDecimal(ci.getQuantity())));
			}

			// 2) insert into orders and get order id
			String insertOrderSql = "INSERT INTO orders (user_id, total_amount, status) VALUES (?, ?, ?)";
			int orderId;
			try (PreparedStatement pst = con.prepareStatement(insertOrderSql, Statement.RETURN_GENERATED_KEYS)) {
				pst.setInt(1, currentUser.getUserId());
				pst.setBigDecimal(2, total);
				pst.setString(3, "Pending");
				pst.executeUpdate();
				try (ResultSet rs = pst.getGeneratedKeys()) {
					if (rs.next())
						orderId = rs.getInt(1);
					else
						throw new SQLException("Creating order failed, no ID obtained.");
				}
			}

			// 3) insert order_details and update stock
			String insertDetailSql = "INSERT INTO order_details (order_id, product_id, quantity, price_per_unit) VALUES (?, ?, ?, ?)";
			String updateStockSql = "UPDATE products SET stock_quantity = stock_quantity - ? WHERE product_id = ? AND stock_quantity >= ?";

			for (OrderDetail ci : cart) {
				// insert detail
				try (PreparedStatement pst = con.prepareStatement(insertDetailSql)) {
					pst.setInt(1, orderId);
					pst.setInt(2, ci.getProductId());
					pst.setInt(3, ci.getQuantity());
					pst.setBigDecimal(4, ci.getPricePerUnit());
					pst.executeUpdate();
				}

				// update stock (ensure not negative)
				try (PreparedStatement pst2 = con.prepareStatement(updateStockSql)) {
					pst2.setInt(1, ci.getQuantity());
					pst2.setInt(2, ci.getProductId());
					pst2.setInt(3, ci.getQuantity());
					int updated = pst2.executeUpdate();
					if (updated == 0) {
						// insufficient stock -> rollback
						throw new SQLException("Insufficient stock for product id: " + ci.getProductId());
					}
				}
			}

			// 4) commit
			con.commit();

			// Clear cart from session
			session.removeAttribute("cartForOrder");

			// redirect to order confirmation
			response.sendRedirect("order-confirmation.jsp?orderId=" + orderId);

		} catch (Exception e) {
			e.printStackTrace();
			if (con != null) {
				try {
					con.rollback();
				} catch (SQLException ex) {
					ex.printStackTrace();
				}
			}
			response.sendRedirect("cart.jsp?error=order_failed");
		} finally {
			if (con != null) {
				try {
					con.setAutoCommit(true);
					con.close();
				} catch (SQLException ignored) {
				}
			}
		}
	}
}
