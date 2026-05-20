package com.databaseconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBconnectionTask1 {

	public static void main(String[] args) {

		try {

			// 1. Load MySQL Driver
			Class.forName("com.mysql.cj.jdbc.Driver"); // Driver interface

			// 2.Establish a Connection
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb", "root", "12345");

			// 3.Create a Statement
			Statement st = con.createStatement();

			// 4. INSERT Query
			String query = "INSERT INTO students VALUES(2,'Akash')";

			// 5. Execute INSERT Query
			int rows = st.executeUpdate(query);

			System.out.println(rows + " row inserted");

			// SELECT
			ResultSet rs = st.executeQuery("SELECT * FROM students");

			// 5.Display Records
			while (rs.next()) {
				System.out.println(rs.getInt("id") + " " + rs.getString("name"));
			}

			// Close Connection
			con.close();

		} catch (Exception e) {
			System.out.println(e);
		}

	}

}
