package com.tweeter.repository.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tweeter.repository.db.DBConnection;
import com.tweeter.repository.dto.Users;

public class UserDAO {

	public boolean userRegistration(Users user) {
		String query = "INSERT INTO Users(username,name,password,phone_number,dob) VALUES(?,?,?,?,?)";
		try{
			Connection conn = DBConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setString(1, user.getUserName());
			pstmt.setString(2, user.getName());
			pstmt.setString(3, user.getPassword());
			pstmt.setString(4, String.valueOf(user.getPhoneNumber()));
			pstmt.setDate(5, java.sql.Date.valueOf(user.getDOB())); 
			int rows = pstmt.executeUpdate();
			return rows > 0;
		} 
		catch (SQLException e) {
			System.out.println("\nRegisteration failed..!");
			e.printStackTrace();
		}
		return false;
	}

	public boolean isAlreadyExistUserName(String username) {
		String query = "SELECT * FROM  Users WHERE username = ?";
		try{
			Connection conn = DBConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setString(1, username);
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				if(rs.getString("username").equals(username)) {
					return false;
				}
			}
		} 
		catch (SQLException e) {
			System.out.println("\nRegisteration failed..!");
			e.printStackTrace();
		}
		return true;
	}

	public boolean checkUserLogin(String username, String password) {
		String query = "SELECT * FROM  Users WHERE username = ?";
		try{
			Connection conn = DBConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setString(1, username);
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				if(rs.getString("username").equals(username) && rs.getString("password").equals(password)) {
					return true;
				}
			}
		} 
		catch (SQLException e) {
			System.out.println("\nLogin failed..!");
			e.printStackTrace();
		}
		return false;
	}

	public List<Users> viewFollowers(String userName) {
		List<Users> user = new ArrayList<>();
		//followers
		String query = "SELECT * FROM  FollowRequest  WHERE receiverName = ? AND status ='ACCEPT'";
		try{
			Connection conn = DBConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setString(1, userName);
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				String username = rs.getString("username");
				String name = rs.getString("name");
				Users u = new Users(username,name);
				user.add(u);
			}
		}
		catch (SQLException e) {
			System.out.println("\nGet the Followers failed..!/n");
			e.printStackTrace();
		}
		return user;
	}

	public List<Users> viewFollowing(String userName) {
		List<Users> user = new ArrayList<>();
		//following
		String query = "SELECT * FROM  FollowRequest WHERE senderName = ? AND status ='ACCEPT'";
		try{
			Connection conn = DBConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setString(1, userName);
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				String username = rs.getString("username");
				String name = rs.getString("name");
				Users u = new Users(username,name);
				user.add(u);
			}
		}
		catch (SQLException e) {
			System.out.println("\nGet the Following failed..!/n");
			e.printStackTrace();
		}
		return user;
	}
	public List<Users> getAllUser(String userName) {
		List<Users> user = new ArrayList<>();
		String query = "SELECT * FROM  Users WHERE username != ?";
		try{
			Connection conn = DBConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setString(1, userName);
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				String username = rs.getString("username");
				String name = rs.getString("name");
				Users u = new Users(username,name);
				user.add(u);
			}
		} 
		catch (SQLException e) {
			System.out.println("\nLogin failed..!");
			e.printStackTrace();
		}
		return user;
	}

}
