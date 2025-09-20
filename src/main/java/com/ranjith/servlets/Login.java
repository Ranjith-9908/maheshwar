package com.ranjith.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.ranjith.DAOimpl.UserDAOimpl;
import com.ranjith.beans.User;

@WebServlet("/Login")
public class Login extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public Login() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("userName");
        String password = request.getParameter("password");

        UserDAOimpl udi = new UserDAOimpl();
        User user = udi.validateLogin(username, password);

        if (user != null) {
            // ✅ Keep the full User object in session
            HttpSession session = request.getSession();
            session.setAttribute("currentUser", user);  // Important for AddToCartServlet

            // ✅ Optionally also store ID separately if you often use it
            session.setAttribute("userId", user.getUserId());

            // ✅ Redirect based on role
            if ("admin".equalsIgnoreCase(user.getRole())) {
                response.sendRedirect("adminhome.jsp");
            } else {
                response.sendRedirect("HomeServlet");
            }

        } else {
            // Invalid login
            response.sendRedirect("login.jsp?error=1");
        }
    }
}
