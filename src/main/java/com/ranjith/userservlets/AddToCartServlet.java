package com.ranjith.userservlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.ranjith.DAOimpl.CartItemDAOimpl;
import com.ranjith.beans.User;

@WebServlet("/AddToCartServlet")
public class AddToCartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User currentUser = (User) session.getAttribute("currentUser");

        if (currentUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            int userId = currentUser.getUserId();
            
            // Use robust parameter parsing to prevent NumberFormatException
            String productIdParam = request.getParameter("productId");
            String quantityParam = request.getParameter("quantity");
            
            if (productIdParam == null || quantityParam == null) {
                // Redirect to the CartServlet with a specific error
                response.sendRedirect("CartServlet?error=addToCartFailed");
                return;
            }
            
            int productId = Integer.parseInt(productIdParam);
            int quantity = Integer.parseInt(quantityParam);

            CartItemDAOimpl dao = new CartItemDAOimpl();
            boolean added = dao.addToCart(userId, productId, quantity);

            if (added) {
                // On success, redirect to the CartServlet to display the cart
                response.sendRedirect("CartServlet"); 
            } else {
                // On failure, redirect back to the CartServlet with an error message
                response.sendRedirect("CartServlet?error=addToCartFailed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            // Catch any other exceptions and redirect to the CartServlet with an error
            response.sendRedirect("CartServlet?error=addToCartFailed");
        }
    }
}
