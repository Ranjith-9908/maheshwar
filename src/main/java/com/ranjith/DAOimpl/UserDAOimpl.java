
package com.ranjith.DAOimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.ranjith.DAO.UserDAO;
import com.ranjith.beans.User;
import com.ranjith.utility.ConnectionDatabase;

public class UserDAOimpl implements UserDAO {

	@Override
	public boolean addUser(User user) throws Exception {
		boolean result = false;
		String sql = "INSERT INTO users (first_name, last_name, email, username, password, role) VALUES (?, ?, ?, ?, ?, ?)";

		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, user.getFirstName());
			ps.setString(2, user.getLastName());
			ps.setString(3, user.getEmail());
			ps.setString(4, user.getUsername());
			ps.setString(5, user.getPassword());
			ps.setString(6, user.getRole());

			result = ps.executeUpdate() > 0;
		}
		return result;
	}

	@Override
	public User getUserById(int userId) {
		String sql = "SELECT * FROM users WHERE user_id=?";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setInt(1, userId);
			try (ResultSet rs = pst.executeQuery()) {
				if (rs.next()) {
					return extractUser(rs);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public User getUserByUsername(String username) {
		String sql = "SELECT * FROM users WHERE username=?";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setString(1, username);
			try (ResultSet rs = pst.executeQuery()) {
				if (rs.next()) {
					return extractUser(rs);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<User> getAllUsers() {
		List<User> list = new ArrayList<>();
		String sql = "SELECT * FROM users";
		try (Connection con = ConnectionDatabase.getconnection();
				PreparedStatement pst = con.prepareStatement(sql);
				ResultSet rs = pst.executeQuery()) {

			while (rs.next()) {
				list.add(extractUser(rs));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public boolean updateUser(User user) {
		String sql = "UPDATE users SET first_name=?, last_name=?, email=?, username=?, password=?, role=? WHERE user_id=?";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setString(1, user.getFirstName());
			pst.setString(2, user.getLastName());
			pst.setString(3, user.getEmail());
			pst.setString(4, user.getUsername());
			pst.setString(5, user.getPassword());
			pst.setString(6, user.getRole());
			pst.setInt(7, user.getUserId());

			int result = pst.executeUpdate();
			return result > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean deleteUser(int userId) {
		String sql = "DELETE FROM users WHERE user_id=?";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setInt(1, userId);
			int result = pst.executeUpdate();
			return result > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public User validateLogin(String username, String password) {
		String sql = "SELECT * FROM users WHERE username=? AND password=?";
		try (Connection con = ConnectionDatabase.getconnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setString(1, username);
			pst.setString(2, password); // 👉 later: compare hash instead of plain text

			try (ResultSet rs = pst.executeQuery()) {
				if (rs.next()) {
					System.out.println("✅ User verified: " + rs.getString("username"));
					return extractUser(rs);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	// 🔹 Helper method to avoid repeating code
	private User extractUser(ResultSet rs) throws SQLException {
		User user = new User();
		user.setUserId(rs.getInt("user_id"));
		user.setFirstName(rs.getString("first_name"));
		user.setLastName(rs.getString("last_name"));
		user.setEmail(rs.getString("email"));
		user.setUsername(rs.getString("username"));
		user.setPassword(rs.getString("password")); // plain for now
		user.setRole(rs.getString("role"));
		user.setCreatedAt(rs.getTimestamp("created_at"));
		return user;
	}
}
