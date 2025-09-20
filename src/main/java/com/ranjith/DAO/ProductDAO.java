package com.ranjith.DAO;

import java.util.List;

import com.ranjith.beans.Product;

public interface ProductDAO {
	boolean addProduct(Product product); // Add new product

	Product getProductById(int productId); // Get product by ID

	List<Product> getAllProducts(); // Get all products

	List<Product> getProductsByCategory(int categoryId); // Get products by category

	boolean updateProduct(Product product); // Update product details

	boolean deleteProduct(int productId); // Delete product

	boolean updateStock(int productId, int newQuantity); // Update stock count
}
