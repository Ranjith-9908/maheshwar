package com.ranjith.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;

import com.ranjith.DAOimpl.ProductDAOimpl;
import com.ranjith.beans.Product;

@WebServlet("/UpdateProductServlet")
public class UpdateProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 1. Get parameters safely
            String productIdStr = request.getParameter("productId");
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            String priceStr = request.getParameter("price");
            String size = request.getParameter("size");
            String thickness = request.getParameter("thickness");
            String colour = request.getParameter("colour");
            String stockStr = request.getParameter("stockQuantity");
            String categoryStr = request.getParameter("categoryId");

            // 2. Null / empty checks
            if (productIdStr == null || productIdStr.isEmpty() ||
                name == null || name.isEmpty() ||
                priceStr == null || priceStr.isEmpty() ||
                stockStr == null || stockStr.isEmpty() ||
                categoryStr == null || categoryStr.isEmpty()) {

                System.out.println("❌ Missing required fields in update form!");
                response.sendRedirect("admin-jsp/manage-products.jsp?error=missing_fields");
                return;
            }

            int productId = Integer.parseInt(productIdStr);
            BigDecimal price = new BigDecimal(priceStr);
            int stockQuantity = Integer.parseInt(stockStr);
            int categoryId = Integer.parseInt(categoryStr);

            // 3. Build product object
            Product product = new Product();
            product.setProductId(productId);
            product.setName(name);
            product.setDescription(description != null ? description : "");
            product.setPrice(price);
            product.setSize(size != null ? size : "");
            product.setThickness(thickness != null ? thickness : "");
            product.setColour(colour != null ? colour : "");
            product.setStockQuantity(stockQuantity);
            product.setCategoryId(categoryId);

            // 4. Call DAO
            ProductDAOimpl dao = new ProductDAOimpl();
            boolean updated = dao.updateProduct(product);

            if (updated) {
                System.out.println("✅ Product updated: " + product.getName());
                response.sendRedirect("admin-jsp/manage-products.jsp?success=1");
            } else {
                System.out.println("❌ Failed to update product: " + product.getName());
                response.sendRedirect("admin-jsp/manage-products.jsp?error=update_failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("admin-jsp/manage-products.jsp?error=exception");
        }
    }
}
