package com.ranjith.servlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.File;
import java.io.IOException;

import com.ranjith.DAOimpl.CategoryDAOimpl;
import com.ranjith.beans.Category;

@WebServlet("/CategoryServlet")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, // 1MB
        maxFileSize = 10 * 1024 * 1024, // 10MB
        maxRequestSize = 50 * 1024 * 1024) // 50MB
public class CategoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        CategoryDAOimpl dao = new CategoryDAOimpl();
        String message = "";

        if ("add".equals(action)) {
            try {
                String name = request.getParameter("categoryName");

                // ✅ Handle image upload
                Part filePart = request.getPart("imageUrl");
                String fileName = filePart.getSubmittedFileName();

                // Save uploaded file to /uploads/categories inside project
                String uploadPath = request.getServletContext().getRealPath("") + "uploads" + File.separator + "categories";
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) uploadDir.mkdirs();

                String filePath = uploadPath + File.separator + fileName;
                filePart.write(filePath);

                // Save relative path in DB
                String imageUrl = "uploads/categories/" + fileName;

                Category category = new Category();
                category.setCategoryName(name);
                category.setImageUrl(imageUrl);

                dao.addCategory(category);
                message = "Category added successfully ✅";
            } catch (Exception e) {
                message = "❌ Failed to add category: " + e.getMessage();
                e.printStackTrace();
            }

        } else if ("update".equals(action)) {
            try {
                int id = Integer.parseInt(request.getParameter("categoryId"));
                String name = request.getParameter("categoryName");

                Category category = new Category();
                category.setCategoryId(id);
                category.setCategoryName(name);

                // Optional: if new image uploaded
                Part filePart = request.getPart("image");
                if (filePart != null && filePart.getSize() > 0) {
                    String fileName = filePart.getSubmittedFileName();
                    String uploadPath = request.getServletContext().getRealPath("") + "uploads/categories";
                    File uploadDir = new File(uploadPath);
                    if (!uploadDir.exists()) uploadDir.mkdirs();

                    String filePath = uploadPath + File.separator + fileName;
                    filePart.write(filePath);
                    category.setImageUrl("uploads/categories/" + fileName);
                }

                dao.updateCategory(category);
                message = "Category updated successfully ✅";
            } catch (Exception e) {
                message = "❌ Failed to update category: " + e.getMessage();
                e.printStackTrace();
            }

        } else if ("delete".equals(action)) {
            try {
                int id = Integer.parseInt(request.getParameter("categoryId"));
                dao.deleteCategory(id);
                message = "Category deleted successfully ";
            } catch (Exception e) {
                message = "❌ Failed to delete category: " + e.getMessage();
                e.printStackTrace();
            }
        }

        request.setAttribute("message", message);
        RequestDispatcher rd = request.getRequestDispatcher("admin-jsp/manage-categories.jsp");
        rd.forward(request, response);
    }
}
