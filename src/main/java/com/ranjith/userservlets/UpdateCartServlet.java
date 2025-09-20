
package com.ranjith.userservlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.ranjith.DAOimpl.CartItemDAOimpl;

@WebServlet("/UpdateCartServlet")
public class UpdateCartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int cartId = Integer.parseInt(request.getParameter("cartId"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));
    
            CartItemDAOimpl dao = new CartItemDAOimpl();
            dao.updateCartItem(cartId, quantity);
    
            response.sendRedirect("CartServlet");
        } catch (NumberFormatException e) {
            e.printStackTrace();
            response.sendRedirect("CartServlet?error=invalidUpdate");
        }
    }
}