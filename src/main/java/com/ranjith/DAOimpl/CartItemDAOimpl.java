package com.ranjith.DAOimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.ranjith.DAO.CartltemDAO;
import com.ranjith.beans.CartItem;
import com.ranjith.utility.ConnectionDatabase;

public class CartItemDAOimpl implements CartltemDAO {

	@Override
	public boolean addToCart(int userId, int productId, int quantity) {
		boolean result = false;
		String checkSql = "SELECT quantity FROM cart_items WHERE user_id=? AND product_id=?";
		String updateSql = "UPDATE cart_items SET quantity=? WHERE user_id=? AND product_id=?";
		String insertSql = "INSERT INTO cart_items (user_id, product_id, quantity) VALUES (?,?,?)";

		try (Connection con = ConnectionDatabase.getconnection()) {
			con.setAutoCommit(false); // Start transaction

			try (PreparedStatement psCheck = con.prepareStatement(checkSql)) {
				psCheck.setInt(1, userId);
				psCheck.setInt(2, productId);
				ResultSet rs = psCheck.executeQuery();

				if (rs.next()) {
					// Product already exists in cart, so update quantity
					int existingQty = rs.getInt("quantity");
					int newQty = existingQty + quantity;

					try (PreparedStatement psUpdate = con.prepareStatement(updateSql)) {
						psUpdate.setInt(1, newQty);
						psUpdate.setInt(2, userId);
						psUpdate.setInt(3, productId);
						result = psUpdate.executeUpdate() > 0;
					}
				} else {
					// Product does not exist, so insert a new row
					try (PreparedStatement psInsert = con.prepareStatement(insertSql)) {
						psInsert.setInt(1, userId);
						psInsert.setInt(2, productId);
						psInsert.setInt(3, quantity);
						result = psInsert.executeUpdate() > 0;
					}
				}

				if (result) {
					con.commit(); // Commit the transaction on success
				} else {
					con.rollback(); // Rollback on failure
				}

			} catch (SQLException e) {
				con.rollback(); // Rollback on SQL exception
				throw e; // Rethrow to be caught by the outer block
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}

	@Override
	public boolean removeFromCart(int cartItemId) {
		boolean result = false;

		try (Connection con = ConnectionDatabase.getconnection()) {
			String sql = "DELETE FROM cart_items WHERE cart_item_id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, cartItemId);
			result = ps.executeUpdate() > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	@Override
	public boolean updateCartItem(int cartItemId, int quantity) {
		boolean result = false;
		
		try (Connection con = ConnectionDatabase.getconnection()) {
			String sql = "UPDATE cart_items SET quantity=? WHERE cart_item_id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, quantity);
			ps.setInt(2, cartItemId);
			result = ps.executeUpdate() > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<CartItem> getCartByUserId(int userId) {
		List<CartItem> cartItems = new ArrayList<>();
		try (Connection con = ConnectionDatabase.getconnection()) {
			String sql = "SELECT c.cart_item_id, c.product_id, c.quantity, "
					+ "p.name, p.price, p.image_url, p.stock_quantity "
					+ "FROM cart_items c JOIN products p ON c.product_id = p.product_id "
					+ "WHERE c.user_id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, userId);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				CartItem item = new CartItem();
				item.setCartId(rs.getInt("cart_item_id"));
				item.setProductId(rs.getInt("product_id"));
				item.setQuantity(rs.getInt("quantity"));
				item.setName(rs.getString("name"));
				item.setPrice(rs.getBigDecimal("price"));
				item.setImageUrl(rs.getString("image_url"));
				item.setStockQuantity(rs.getInt("stock_quantity"));
				cartItems.add(item);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return cartItems;
	}

	@Override
	public void clearCart(int userId) {
		try (Connection con = ConnectionDatabase.getconnection()) {
			String sql = "DELETE FROM cart_items WHERE user_id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, userId);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}