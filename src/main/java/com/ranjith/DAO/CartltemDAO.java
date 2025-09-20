package com.ranjith.DAO;

import java.util.List;

import com.ranjith.beans.CartItem;

public interface CartltemDAO {
	boolean addToCart(int userId, int productId, int quantity); // Add product to cart

	boolean removeFromCart(int cartItemId); // Remove one item

	boolean updateCartItem(int cartItemId, int quantity); // Update quantity

	List<CartItem> getCartByUserId(int userId); // Get all items for a user

	void clearCart(int userId); // Clear user cart after order
}
