package com.ranjith.DAO;

import java.util.List;

import com.ranjith.beans.User;

public interface UserDAO {
	boolean addUser(User user) throws Exception; // Register new user

	User getUserById(int userId); // Find user by ID

	User getUserByUsername(String username); // Find user by username

	List<User> getAllUsers(); // Fetch all users

	boolean updateUser(User user); // Update user details

	boolean deleteUser(int userId); // Delete user

	User validateLogin(String username, String password); // Login check
}
