package com.ranjith.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ranjith.DAO.CategoryDAO;
import com.ranjith.beans.Category;
import com.ranjith.utility.ConnectionDatabase;

public class CategoryDAOimpl implements CategoryDAO {

	@Override
	public boolean addCategory(Category category) {
		boolean inserted = false;
		String sql = "INSERT INTO categories (category_name, image_url) VALUES (?, ?)";

		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setString(1, category.getCategoryName());
			pst.setString(2, category.getImageUrl());

			int result = pst.executeUpdate();
			if (result > 0) {
				inserted = true;
				System.out.println("✅ Category inserted: " + category.getCategoryName());
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return inserted;
	}

	@Override
	public Category getCategoryById(int categoryId) {
		Category category = null;
		String sql = "SELECT * FROM categories WHERE category_id = ?";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setInt(1, categoryId);
			ResultSet rs = pst.executeQuery();

			if (rs.next()) {
				category = new Category();
				category.setCategoryId(rs.getInt("category_id"));
				category.setCategoryName(rs.getString("category_name"));
				category.setImageUrl(rs.getString("image_url"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return category;
	}

	@Override
	public Category getCategoryByName(String name) {
		Category category = null;
		String sql = "SELECT * FROM categories WHERE category_name = ?";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setString(1, name);
			ResultSet rs = pst.executeQuery();

			if (rs.next()) {
				category = new Category();
				category.setCategoryId(rs.getInt("category_id"));
				category.setCategoryName(rs.getString("category_name"));
				category.setImageUrl(rs.getString("image_url"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return category;
	}

	@Override
	public List<Category> getAllCategories() {
	    List<Category> categories = new ArrayList<>();
	    String sql = "SELECT * FROM categories";
	    try (Connection con = ConnectionDatabase.getconnection();
	         PreparedStatement pst = con.prepareStatement(sql);
	         ResultSet rs = pst.executeQuery()) {

	        while (rs.next()) {
	            Category category = new Category();
	            category.setCategoryId(rs.getInt("category_id"));
	            category.setCategoryName(rs.getString("category_name"));
	            category.setImageUrl(rs.getString("image_url")); // ✅ added
	            categories.add(category);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return categories;
	}

	@Override
	public boolean updateCategory(Category category) {
	    boolean updated = false;
	    String sql = "UPDATE categories SET category_name = ?, image_url = ? WHERE category_id = ?"; // ✅ updated
	    try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

	        pst.setString(1, category.getCategoryName());
	        pst.setString(2, category.getImageUrl());
	        pst.setInt(3, category.getCategoryId());

	        int result = pst.executeUpdate();
	        if (result > 0) {
	            updated = true;
	            System.out.println("✅ Category updated: " + category.getCategoryName());
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return updated;
	}

	@Override
	public boolean deleteCategory(int categoryId) {
		boolean deleted = false;
		String sql = "DELETE FROM categories WHERE category_id = ?";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setInt(1, categoryId);

			int result = pst.executeUpdate();
			if (result > 0) {
				deleted = true;
				System.out.println("🗑️ Category deleted with ID: " + categoryId);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return deleted;
	}
	public List<Category> searchCategories(String keyword) {
	    List<Category> categories = new ArrayList<>();
	    String sql = "SELECT * FROM categories WHERE category_name LIKE ?";
	    try (Connection con = ConnectionDatabase.getconnection();
	         PreparedStatement pst = con.prepareStatement(sql)) {

	        pst.setString(1, "%" + keyword + "%");
	        ResultSet rs = pst.executeQuery();

	        while (rs.next()) {
	            Category category = new Category();
	            category.setCategoryId(rs.getInt("category_id"));
	            category.setCategoryName(rs.getString("category_name"));
	            category.setImageUrl(rs.getString("image_url"));
	            categories.add(category);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return categories;
	}

}
