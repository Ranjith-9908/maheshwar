package com.ranjith.userservlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import com.ranjith.DAOimpl.OrderDAOimpl;
import com.ranjith.beans.Order;
import com.ranjith.beans.User;

@WebServlet("/MyOrdersServlet")
public class MyOrdersServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User currentUser = (User) session.getAttribute("currentUser");

        if (currentUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        OrderDAOimpl dao = new OrderDAOimpl();
        List<Order> orders = dao.getOrdersByUserId(currentUser.getUserId());

        request.setAttribute("orders", orders);
        request.getRequestDispatcher("user-jsp/myorders.jsp").forward(request, response);
    }
}
