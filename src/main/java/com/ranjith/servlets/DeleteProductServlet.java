package com.ranjith.servlets;

import com.ranjith.DAOimpl.ProductDAOimpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/DeleteProductServlet")
public class DeleteProductServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int productId = Integer.parseInt(request.getParameter("id"));

            ProductDAOimpl dao = new ProductDAOimpl();
            boolean deleted = dao.deleteProduct(productId);

            if (deleted) {
                response.sendRedirect("admin/manage-products.jsp?deleted=1");
            } else {
                response.sendRedirect("admin/manage-products.jsp?error=1");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("admin/manage-products.jsp?error=1");
        }
    }
}
