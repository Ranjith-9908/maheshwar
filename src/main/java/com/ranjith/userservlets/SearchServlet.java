package com.ranjith.userservlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import com.ranjith.DAOimpl.ProductDAOimpl;
import com.ranjith.DAOimpl.CategoryDAOimpl;
import com.ranjith.beans.Product;
import com.ranjith.beans.Category;

@WebServlet("/SearchServlet")
public class SearchServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String query = request.getParameter("query");
        
        ProductDAOimpl productDAO = new ProductDAOimpl();
        CategoryDAOimpl categoryDAO = new CategoryDAOimpl();

        // Search in products
        List<Product> products = productDAO.searchProducts(query);

        // Search in categories
        List<Category> categories = categoryDAO.searchCategories(query);

        request.setAttribute("products", products);
        request.setAttribute("categories", categories);
        request.setAttribute("searchQuery", query);

        request.getRequestDispatcher("user-jsp/search-results.jsp").forward(request, response);
    }
}
