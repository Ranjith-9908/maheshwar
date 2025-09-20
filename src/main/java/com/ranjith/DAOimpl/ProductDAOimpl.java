package com.ranjith.DAOimpl;

import com.ranjith.DAO.ProductDAO;
import com.ranjith.beans.Product;
import com.ranjith.utility.ConnectionDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOimpl implements ProductDAO {

	// ---------- Helpers ----------
	private Product mapRow(ResultSet rs) throws SQLException {
		Product p = new Product();
		p.setProductId(rs.getInt("product_id"));
		p.setName(rs.getString("name"));
		p.setDescription(rs.getString("description"));
		p.setPrice(rs.getBigDecimal("price"));
		p.setSize(rs.getString("size"));
		p.setThickness(rs.getString("thickness"));
		p.setColour(rs.getString("colour"));
		p.setStockQuantity(rs.getInt("stock_quantity"));
		p.setImageUrl(rs.getString("image_url"));
		p.setCategoryId(rs.getInt("category_id"));
		return p;
	}

	// ---------- CRUD ----------
	@Override
	public boolean addProduct(Product product) {
		String sql = "INSERT INTO products "
				+ "(name, description, price, size, thickness, colour, stock_quantity, image_url, category_id) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setString(1, product.getName());
			pst.setString(2, product.getDescription());
			pst.setBigDecimal(3, product.getPrice());
			pst.setString(4, product.getSize());
			pst.setString(5, product.getThickness());
			pst.setString(6, product.getColour());
			pst.setInt(7, product.getStockQuantity());
			pst.setString(8, product.getImageUrl());
			pst.setInt(9, product.getCategoryId());

			return pst.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public Product getProductById(int productId) {
		String sql = "SELECT * FROM products WHERE product_id = ?";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setInt(1, productId);
			try (ResultSet rs = pst.executeQuery()) {
				if (rs.next()) {
					return mapRow(rs);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null; // not found
	}

	@Override
	public List<Product> getAllProducts() {
		List<Product> list = new ArrayList<>();
		String sql = "SELECT * FROM products ORDER BY product_id DESC";
		try (Connection con = ConnectionDatabase.getconnection();
				PreparedStatement pst = con.prepareStatement(sql);
				ResultSet rs = pst.executeQuery()) {

			while (rs.next()) {
				list.add(mapRow(rs));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<Product> getProductsByCategory(int categoryId) {
		List<Product> list = new ArrayList<>();
		String sql = "SELECT * FROM products WHERE category_id = ? ORDER BY product_id DESC";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setInt(1, categoryId);
			try (ResultSet rs = pst.executeQuery()) {
				while (rs.next()) {
					list.add(mapRow(rs));
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public boolean updateProduct(Product product) {
		String sql = "UPDATE products SET "
				+ "name = ?, description = ?, price = ?, size = ?, thickness = ?, colour = ?, "
				+ "stock_quantity = ?, image_url = ?, category_id = ? " + "WHERE product_id = ?";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setString(1, product.getName());
			pst.setString(2, product.getDescription());
			pst.setBigDecimal(3, product.getPrice());
			pst.setString(4, product.getSize());
			pst.setString(5, product.getThickness());
			pst.setString(6, product.getColour());
			pst.setInt(7, product.getStockQuantity());
			pst.setString(8, product.getImageUrl());
			pst.setInt(9, product.getCategoryId());
			pst.setInt(10, product.getProductId());

			return pst.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean deleteProduct(int productId) {
		String sql = "DELETE FROM products WHERE product_id = ?";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setInt(1, productId);
			return pst.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean updateStock(int productId, int newQuantity) {
		String sql = "UPDATE products SET stock_quantity = ? WHERE product_id = ?";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setInt(1, newQuantity);
			pst.setInt(2, productId);
			return pst.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	public List<Product> searchProducts(String keyword) {
		List<Product> products = new ArrayList<>();
		String sql = "SELECT * FROM products WHERE name LIKE ? OR description LIKE ?";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setString(1, "%" + keyword + "%");
			pst.setString(2, "%" + keyword + "%");

			ResultSet rs = pst.executeQuery();
			while (rs.next()) {
				Product product = new Product();
				product.setProductId(rs.getInt("product_id"));
				product.setName(rs.getString("name"));
				product.setDescription(rs.getString("description"));
				product.setPrice(rs.getBigDecimal("price"));
				product.setImageUrl(rs.getString("image_url"));
				products.add(product);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return products;
	}

}
