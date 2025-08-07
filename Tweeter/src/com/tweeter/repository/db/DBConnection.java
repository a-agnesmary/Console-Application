package com.tweeter.repository.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	private final static String URL = "jdbc:mysql://localhost:3306/Tweets";
	private final static String USER = "root";
	private final static String PASSWORD = "Agnes@2002";

	private static Connection connection;

	public static Connection getConnection() {
		try {
			if (connection == null) {
				connection = DriverManager.getConnection(URL, USER, PASSWORD);
			}
		} 
		catch (SQLException e) {
			System.out.println("\nError...connection failed..!!\n");
			e.printStackTrace();
		}
		return connection;

	}

}
