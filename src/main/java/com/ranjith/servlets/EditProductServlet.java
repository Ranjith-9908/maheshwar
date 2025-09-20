package com.ranjith.servlets;

import com.ranjith.DAOimpl.ProductDAOimpl;
import com.ranjith.beans.Product;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/EditProductServlet")
public class EditProductServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int productId = Integer.parseInt(request.getParameter("productId"));

        ProductDAOimpl dao = new ProductDAOimpl();
        Product product = dao.getProductById(productId);

        if (product != null) {
            request.setAttribute("product", product);
            RequestDispatcher rd = request.getRequestDispatcher("admin-jsp/edit-product.jsp");
            rd.forward(request, response);
        } else {
            response.sendRedirect("admin-jsp/manage-products.jsp?error=notfound");
        }
    }
}
