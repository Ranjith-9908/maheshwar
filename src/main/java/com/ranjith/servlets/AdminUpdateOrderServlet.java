package com.ranjith.servlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

import com.ranjith.DAOimpl.OrderDAOimpl;

@WebServlet("/AdminUpdateOrderServlet")
public class AdminUpdateOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int orderId = Integer.parseInt(request.getParameter("orderId"));
        String status = request.getParameter("status");

        try {
            OrderDAOimpl dao = new OrderDAOimpl();
            dao.updateOrderStatus(orderId, status);
            response.sendRedirect("AdminViewOrdersServlet");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("AdminViewOrdersServlet?error=updateFailed");
        }
    }
}
