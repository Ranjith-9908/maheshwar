package com.ranjith.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.RequestDispatcher;

import java.io.IOException;

import com.ranjith.DAOimpl.UserDAOimpl;
import com.ranjith.beans.User;

@WebServlet("/AdminUpdateUserServlet")
public class AdminUpdateUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = Integer.parseInt(request.getParameter("userId"));
        UserDAOimpl dao = new UserDAOimpl();
        User user = dao.getUserById(userId);

        if (user != null) {
            request.setAttribute("user", user);
            RequestDispatcher rd = request.getRequestDispatcher("admin-jsp/edit-user.jsp");
            rd.forward(request, response);
        } else {
            response.sendRedirect("AdminViewUsersServlet?error=userNotFound");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int userId = Integer.parseInt(request.getParameter("userId"));
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String role = request.getParameter("role");

            User user = new User();
            user.setUserId(userId);
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setEmail(email);
            user.setUsername(username);
            user.setPassword(password);
            user.setRole(role);

            UserDAOimpl dao = new UserDAOimpl();
            boolean updated = dao.updateUser(user);

            if (updated) {
                response.sendRedirect("AdminViewUsersServlet?success=updated");
            } else {
                response.sendRedirect("AdminViewUsersServlet?error=updateFailed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("AdminViewUsersServlet?error=updateFailed");
        }
    }
}
