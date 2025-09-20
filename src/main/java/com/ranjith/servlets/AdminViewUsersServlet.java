package com.ranjith.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;

import java.io.IOException;
import java.util.List;

import com.ranjith.DAOimpl.UserDAOimpl;
import com.ranjith.beans.User;

@WebServlet("/AdminViewUsersServlet")
public class AdminViewUsersServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            UserDAOimpl dao = new UserDAOimpl();
            List<User> users = dao.getAllUsers();

            request.setAttribute("users", users);
            RequestDispatcher rd = request.getRequestDispatcher("/admin-jsp/view-users.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Could not load users.");
            RequestDispatcher rd = request.getRequestDispatcher("/admin-jsp/view-users.jsp");
            rd.forward(request, response);
        }
    }
}
