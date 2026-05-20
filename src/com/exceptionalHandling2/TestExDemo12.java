package com.exceptionalHandling2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

//ClassNotFoundException
public class TestExDemo12 {

	public static void main(String[] args) {
		Connection con = null;
		// Step1:Loading the driver
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");// Unhandled exception type ClassNotFoundException
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		System.out.println("Driver class has been loaded!!");

		// Step2:Establishing connection to SQL
		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch70", "root", "12345");
			Statement st = con.createStatement();
			String sql = "SELECT * FROM student;";
			ResultSet rs = st.executeQuery(sql);

			while (rs.next()) {
				System.out.println("ID:" + rs.getInt(1));
				System.out.println("Name:" + rs.getString(2));
				System.out.println("marks:" + rs.getInt(3));
				System.out.println("---------------");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		System.out.println("connecting to DB!!");

		// Step3:Create a Statement

	}
}
