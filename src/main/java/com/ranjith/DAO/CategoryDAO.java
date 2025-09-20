package com.ranjith.DAO;

import java.util.List;

import com.ranjith.beans.Category;

public interface CategoryDAO {
	boolean addCategory(Category category); // Add new category

	Category getCategoryById(int categoryId); // Get category by ID

	Category getCategoryByName(String name); // Get category by name

	List<Category> getAllCategories(); // List all categories

	boolean updateCategory(Category category); // Update category

	boolean deleteCategory(int categoryId); // Delete category
}
