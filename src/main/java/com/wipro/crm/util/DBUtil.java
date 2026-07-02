package com.wipro.crm.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
	public static Connection con;

	public static Connection getDBConnection() {
		String url = "jdbc:oracle:thin:@localhost:1521:xe";
		String username = "test";
		String password = "sanjeet";
		Connection con = null;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con = DriverManager.getConnection(url, username, password);
			System.out.println(" Created successfully");
		} catch (Exception e) {
			System.err.println("Error establishing database connection:");
			e.printStackTrace();
		}
		return con;
	}
}

