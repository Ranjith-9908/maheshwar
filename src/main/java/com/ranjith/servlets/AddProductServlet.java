package com.ranjith.servlets;

import com.ranjith.DAOimpl.ProductDAOimpl;
import com.ranjith.beans.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Paths;

@WebServlet("/AddProductServlet")
@MultipartConfig 
public class AddProductServlet extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			String name = request.getParameter("name");
			String description = request.getParameter("description");
			BigDecimal price = new BigDecimal(request.getParameter("price"));
			String size = request.getParameter("size");
			String thickness = request.getParameter("thickness");
			String colour = request.getParameter("colour");
			int stockQuantity = Integer.parseInt(request.getParameter("stockQuantity"));
			Part filePart = request.getPart("imageurl");
			String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

			// Save uploaded file into your project "images" folder
			String uploadPath = getServletContext().getRealPath("") + "images";
			File uploadDir = new File(uploadPath);
			if (!uploadDir.exists()) {
				uploadDir.mkdir();
			}

			// Save the file
			filePart.write(uploadPath + File.separator + fileName);
			int categoryId = Integer.parseInt(request.getParameter("categoryId"));

			Product product = new Product();
			product.setName(name);
			product.setDescription(description);
			product.setPrice(price);
			product.setSize(size);
			product.setThickness(thickness);
			product.setColour(colour);
			product.setStockQuantity(stockQuantity);
			 product.setImageUrl("images/" + fileName); 
			product.setCategoryId(categoryId);

			ProductDAOimpl dao = new ProductDAOimpl();
			boolean added = dao.addProduct(product);

			if (added) {
				response.sendRedirect("admin-jsp/manage-products.jsp?success=1");
			} else {
				response.sendRedirect("admin-jsp/manage-products.jsp?error=1");
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.sendRedirect("admin-jsp/manage-products.jsp?error=1");
		}
	}
}
