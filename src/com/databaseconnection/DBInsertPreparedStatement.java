package com.databaseconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DBInsertPreparedStatement {

	public static void main(String[] args) {

		try {
//			SELECT -->	executeQuery()
//			INSERT -->	executeUpdate()
//			UPDATE -->	executeUpdate()
//			DELETE -->	executeUpdate()

			Connection con = DBrealConnection.getConnection();
			// 3.used prepared statement with inserting rows
			PreparedStatement ps = con.prepareStatement("INSERT INTO movies\r\n"
					+ "(movie_id, title, director, genre, release_date,\r\n"
					+ " show_time, duration_minutes, ticket_price)\r\n" + "VALUES\r\n" + "\r\n"
					+ "(1, 'Inception', 'Christopher Nolan', 'Sci-Fi',\r\n"
					+ " '2010-07-16', '18:30:00', 148, 250.00),\r\n" + "\r\n"
					+ "(2, 'Interstellar', 'Christopher Nolan', 'Sci-Fi',\r\n"
					+ " '2014-11-07', '21:00:00', 169, 300.00),\r\n" + "\r\n"
					+ "(3, 'Bahubali', 'S. S. Rajamouli', 'Action',\r\n"
					+ " '2015-07-10', '17:45:00', 159, 220.00),\r\n" + "\r\n"
					+ "(4, 'KGF', 'Prashanth Neel', 'Action',\r\n" + " '2018-12-21', '20:15:00', 156, 280.00),\r\n"
					+ "\r\n" + "(5, '3 Idiots', 'Rajkumar Hirani', 'Comedy',\r\n"
					+ " '2009-12-25', '16:00:00', 170, 200.00);");

			int rowsAffected = ps.executeUpdate();

			// 5.Display Records
			System.out.println(rowsAffected + " rows inserted successfully");

			// Close Connection
			ps.close();
			con.close();

		} catch (Exception e) {
			System.out.println(e);
		}

	}
}
