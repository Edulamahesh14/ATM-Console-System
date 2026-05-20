package com.databaseconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

//DML--->
//INSERT
//UPDATE
//DELETE

//DDL-->
//CREATE
//ALTER
//DROP
//TRUNCATE
//RENAME

public class DBCoonectionTask {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {

			// 1.Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2.Establish Connection
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch70", "root", "12345");

			while (true) {

				System.out.println("\n===== MOVIE TICKET CRUD MENU =====");
				System.out.println("1. Insert");
				System.out.println("2. Update");
				System.out.println("3. Delete");
				System.out.println("4. Display");
				System.out.println("5. Exit");

				System.out.print("Enter your choice: ");

				int choice = sc.nextInt();

				switch (choice) {

				// ================= INSERT =================
				case 1:

					System.out.print("Enter Ticket ID: ");
					int id = sc.nextInt();

					sc.nextLine();

					System.out.print("Enter Movie Name: ");
					String movieName = sc.nextLine();

					System.out.print("Enter Ticket Price: ");
					int ticketPrice = sc.nextInt();

					PreparedStatement insertPs = con.prepareStatement(
							"INSERT INTO movieticket(ticket_id,movie_name,ticket_price) VALUES(?,?,?)");

					insertPs.setInt(1, id);
					insertPs.setString(2, movieName);
					insertPs.setInt(3, ticketPrice);

					int insertedRows = insertPs.executeUpdate();

					System.out.println(insertedRows + " row inserted successfully");

					insertPs.close();

					break;

				// ================= UPDATE =================
				case 2:

					System.out.print("Enter Ticket ID to Update: ");
					int updateId = sc.nextInt();

					sc.nextLine();

					System.out.print("Enter New Movie Name: ");
					String newMovieName = sc.nextLine();

					System.out.print("Enter New Ticket Price: ");
					int newPrice = sc.nextInt();

					PreparedStatement updatePs = con
							.prepareStatement("UPDATE movieticket SET movie_name=?, ticket_price=? WHERE ticket_id=?");

					updatePs.setString(1, newMovieName);
					updatePs.setInt(2, newPrice);
					updatePs.setInt(3, updateId);

					int updatedRows = updatePs.executeUpdate();

					System.out.println(updatedRows + " row updated successfully");

					updatePs.close();

					break;

				// ================= DELETE =================
				case 3:

					System.out.print("Enter Ticket ID to Delete: ");
					int deleteId = sc.nextInt();

					PreparedStatement deletePs = con.prepareStatement("DELETE FROM movieticket WHERE ticket_id=?");

					deletePs.setInt(1, deleteId);

					int deletedRows = deletePs.executeUpdate();

					System.out.println(deletedRows + " row deleted successfully");

					deletePs.close();

					break;

				// ================= DISPLAY =================
				case 4:

					Statement st = con.createStatement();

					ResultSet rs = st.executeQuery("SELECT * FROM movieticket");

					System.out.println("\n===== MOVIE TICKET TABLE =====");

					while (rs.next()) {

						System.out.println(rs.getInt("ticket_id") + " | " + rs.getString("movie_name") + " | "
								+ rs.getInt("ticket_price") + " | " + rs.getTimestamp("created_at") + " | "
								+ rs.getTimestamp("updated_at"));
					}

					rs.close();
					st.close();

					break;

				// ================= EXIT =================
				case 5:

					System.out.println("Application Closed");

					con.close();
					sc.close();

					System.exit(0);

				default:

					System.out.println("Invalid Choice");
				}
			}

		} catch (Exception e) {
			System.out.println(e);
		}
	}
}