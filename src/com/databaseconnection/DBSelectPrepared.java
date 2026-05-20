package com.databaseconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBSelectPrepared {

	public static void main(String[] args) {

		try {

			// SELECT --> executeQuery()
			// INSERT --> executeUpdate()
			// UPDATE --> executeUpdate()
			// DELETE --> executeUpdate()

			Connection con = DBrealConnection.getConnection();
			// 3. Prepare SELECT Query
			PreparedStatement ps = con.prepareStatement("SELECT * FROM movies");

			// 4. Execute Query
			ResultSet rs = ps.executeQuery();

			// 5. Display Records
			while (rs.next()) {

				System.out.println(rs.getInt("movie_id") + " | " + rs.getString("title") + " | "
						+ rs.getString("director") + " | " + rs.getString("genre"));
			}

			// 6. Close Resources
			rs.close();
			ps.close();
			con.close();

		} catch (Exception e) {
			System.out.println(e);
		}
	}
}