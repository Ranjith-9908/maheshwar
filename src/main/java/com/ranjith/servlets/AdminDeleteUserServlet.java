package com.ranjith.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import com.ranjith.DAOimpl.UserDAOimpl;

@WebServlet("/AdminDeleteUserServlet")
public class AdminDeleteUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AdminDeleteUserServlet() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 1️⃣ Get userId from request parameter
            int userId = Integer.parseInt(request.getParameter("userId"));

            // 2️⃣ Call DAO
            UserDAOimpl dao = new UserDAOimpl();
            boolean deleted = dao.deleteUser(userId);

            // 3️⃣ Redirect based on result
            if (deleted) {
                // ✅ Success → back to user list
                response.sendRedirect("AdminViewUsersServlet?success=deleted");
            } else {
                // ❌ Failed → show error
                response.sendRedirect("AdminViewUsersServlet?error=notDeleted");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("AdminViewUsersServlet?error=exception");
        }
    }

    // Optional: Allow GET as well (useful when delete links are simple <a href>)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
