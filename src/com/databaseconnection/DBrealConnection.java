package com.databaseconnection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBrealConnection {

	static Connection con;

	public static Connection getConnection() {

		try {

			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Create Connection
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch70", "root", "12345");

		} catch (Exception e) {
			System.out.println(e);
		}

		return con;
	}
}