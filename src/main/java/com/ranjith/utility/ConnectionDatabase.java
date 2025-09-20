package com.ranjith.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDatabase {

	static final String url = "jdbc:mysql://localhost:3306/hardware_store";
	static final String user = "root";
	static final String password = "mysql";

	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("connection success");
		} catch (ClassNotFoundException e) {
			System.out.println("connnection failed");

			e.printStackTrace();
		}
	}

	public static Connection getconnection() throws SQLException {
		return DriverManager.getConnection(url, user, password);

	}

}