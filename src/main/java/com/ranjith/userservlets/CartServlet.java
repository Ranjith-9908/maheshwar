package com.ranjith.userservlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import com.ranjith.DAOimpl.CartItemDAOimpl;
import com.ranjith.beans.CartItem;
import com.ranjith.beans.User;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		User currentUser = (User) session.getAttribute("currentUser");

		if (currentUser == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		CartItemDAOimpl dao = new CartItemDAOimpl();
		List<CartItem> cartItems = dao.getCartByUserId(currentUser.getUserId());

		request.setAttribute("cartItems", cartItems);
		List<CartItem> cart = (List<CartItem>) session.getAttribute("cartItems");
		RequestDispatcher rd = request.getRequestDispatcher("/user-jsp/cart.jsp");
		rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		User currentUser = (User) session.getAttribute("currentUser");

		if (currentUser == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		String action = request.getParameter("action");
		if ("clear".equals(action)) {
			CartItemDAOimpl dao = new CartItemDAOimpl();
			dao.clearCart(currentUser.getUserId());
		}

		response.sendRedirect("CartServlet");
	}
}