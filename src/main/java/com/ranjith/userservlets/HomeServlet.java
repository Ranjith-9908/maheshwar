package com.ranjith.userservlets;

import com.ranjith.DAOimpl.CategoryDAOimpl;
import com.ranjith.DAOimpl.ProductDAOimpl;
import com.ranjith.beans.Category;
import com.ranjith.beans.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/HomeServlet")
public class HomeServlet extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		CategoryDAOimpl cdao = new CategoryDAOimpl();
		List<Category> categories = cdao.getAllCategories();

		ProductDAOimpl pdao = new ProductDAOimpl();
		List<Product> featured = pdao.getAllProducts(); // optionally limit in DAO / SQL

		request.setAttribute("categories", categories);
		request.setAttribute("featured", featured.size() > 8 ? featured.subList(0, 8) : featured);

		request.getRequestDispatcher("/user-jsp/userhome.jsp").forward(request, response);
	}
}
