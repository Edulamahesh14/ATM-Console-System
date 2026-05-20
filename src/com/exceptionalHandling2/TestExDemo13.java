package com.exceptionalHandling2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestExDemo13 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");// Unhandled exception type ClassNotFoundException

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch70", "root", "12345");
		Statement st = con.createStatement();
		String sql = "SELECT * FROM student;";
		ResultSet rs = st.executeQuery(sql);

		while (rs.next()) {
			System.out.println("ID:" + rs.getInt(1));
			System.out.println("Name:" + rs.getString(2));
			System.out.println("marks:" + rs.getInt(3));
			System.out.println("---------------");
		}

	}

}
