//package com.ranjith.servlets;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
//import com.ranjith.DAOimpl.UserDAOimpl;
//import com.ranjith.beans.User;
//
//@WebServlet("/Register")
//public class Register extends HttpServlet {
//	private static final long serialVersionUID = 1L;
//
//	public Register() {
//		super();
//	}
//
//	protected void doPost(HttpServletRequest request, HttpServletResponse response)
//			throws ServletException, IOException {
//
//		String firstName = request.getParameter("firstName");
//		String lastName = request.getParameter("lastName");
//		String email = request.getParameter("email");
//		String username = request.getParameter("username");
//		String password = request.getParameter("password");
//		String role = request.getParameter("role");
//
//		User user = new User();
//
//		user.setFirstName(firstName);
//		user.setLastName(lastName);
//		user.setEmail(email);
//		user.setUsername(username);
//		user.setPassword(password);
//		user.setRole(role);
//
//		UserDAOimpl udi = new UserDAOimpl();
//		boolean successfuly = udi.addUser(user);
//
//		if (successfuly) {
//
//			response.sendRedirect("login.jsp");
//		} else {
//
//			response.sendRedirect("Registration.jsp?error=1");
//		}
//
//	}
//
//}

package com.ranjith.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLIntegrityConstraintViolationException;

import com.ranjith.DAOimpl.UserDAOimpl;
import com.ranjith.beans.User;

@WebServlet("/Register")
public class Register extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);

        UserDAOimpl udi = new UserDAOimpl();
        try {
            boolean successfully = udi.addUser(user);

            if (successfully) {
            
                response.sendRedirect("login.jsp?success=1");
            } else {
               
                request.setAttribute("errorMsg", "Registration failed. Please try again.");
                request.getRequestDispatcher("Registration.jsp").forward(request, response);
            }

        } catch (SQLIntegrityConstraintViolationException e) {
          
            request.setAttribute("errorMsg", "Email or Username already exists! Please choose another.");
            request.getRequestDispatcher("Registration.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMsg", "Something went wrong. Please try again.");
            request.getRequestDispatcher("Registration.jsp").forward(request, response);
        }
    }
}

