package com.ranjith.servlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

import com.ranjith.DAOimpl.OrderDAOimpl;
import com.ranjith.beans.Order;

@WebServlet("/AdminViewOrdersServlet")
public class AdminViewOrdersServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            OrderDAOimpl dao = new OrderDAOimpl();
            List<Order> orders = dao.getAllOrders();

            request.setAttribute("orders", orders);
            RequestDispatcher rd = request.getRequestDispatcher("admin-jsp/view-orders.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Could not load orders.");
            RequestDispatcher rd = request.getRequestDispatcher("admin-jsp/view-orders.jsp");
            rd.forward(request, response);
        }
    }
}
