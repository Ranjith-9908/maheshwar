package com.ranjith.userservlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.ranjith.DAOimpl.OrderDAOimpl;
import com.ranjith.beans.Order;
import com.ranjith.beans.User;

@WebServlet("/CancelOrderServlet")
public class CancelOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User currentUser = (User) session.getAttribute("currentUser");

        try {
            int orderId = Integer.parseInt(request.getParameter("orderId"));
            OrderDAOimpl dao = new OrderDAOimpl();

            // Verify order exists and belongs to this user
            Order order = dao.getOrderById(orderId);
            if (order == null || order.getUserId() != currentUser.getUserId()) {
                // not allowed
                response.sendRedirect("MyOrdersServlet?error=notAuthorized");
                return;
            }

            // Only allow cancel if order is pending (optional; uses cancelIfPending)
            boolean cancelled = dao.cancelIfPending(orderId);
            // If you prefer unconditional update, use:
            // boolean cancelled = dao.updateOrderStatus(orderId, "Cancelled");

            if (cancelled) {
                response.sendRedirect("MyOrdersServlet?msg=cancelled");
            } else {
                response.sendRedirect("MyOrdersServlet?error=cancelFailed");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("MyOrdersServlet?error=cancelFailed");
        }
    }
}
