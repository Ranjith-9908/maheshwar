package com.ranjith.servlets;

import java.io.IOException;
import java.util.List;

import com.ranjith.DAOimpl.ProductDAOimpl;
import com.ranjith.beans.Product;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ProductListServlet
 */

@WebServlet("/ProductListServlet")
public class ProductListServlet extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String catParam = request.getParameter("cat");
	    int catId = 0; // default or fallback
	    
	    if (catParam != null && !catParam.isEmpty()) {
	        try {
	            catId = Integer.parseInt(catParam);
	        } catch (NumberFormatException e) {
	           
	            response.sendRedirect("user-jsp/userhome.jsp?error=invalidCategory");
	            return;
	        }
	    } else {
	      
	        response.sendRedirect("user-jsp/userhome.jsp?error=missingCategory");
	        return;
	    }

	    ProductDAOimpl dao = new ProductDAOimpl();
	    List<Product> products = dao.getProductsByCategory(catId);

	    request.setAttribute("products", products);
	    RequestDispatcher rd = request.getRequestDispatcher("user-jsp/productlist.jsp");
	    rd.forward(request, response);
	}

}
