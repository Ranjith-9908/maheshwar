
package com.ranjith.userservlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.ranjith.DAOimpl.CartItemDAOimpl;

@WebServlet("/RemoveFromCartServlet")
public class RemoveFromCartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int cartId = Integer.parseInt(request.getParameter("cartId"));
    
            CartItemDAOimpl dao = new CartItemDAOimpl();
            dao.removeFromCart(cartId);
    
            response.sendRedirect("CartServlet");
        } catch (NumberFormatException e) {
            e.printStackTrace();
            response.sendRedirect("CartServlet?error=invalidRemove");
        }
    }
}