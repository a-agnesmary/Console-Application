package com.tweeter.repository.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tweeter.repository.db.DBConnection; 
import com.tweeter.repository.dto.Tweets;


public class TweetDAO {

	public List<Tweets> getFollowersTweet(String userName) {
		String query = "SELECT * FROM Tweets WHERE username IN (" +
		        "SELECT receiverName FROM FollowRequest WHERE senderName = ? AND status = 'ACCEPT') ORDER BY time DESC";
		
		List<Tweets> tweetList = new ArrayList<>();
		try{
			Connection conn = DBConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setString(1, userName);
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next()) {
				String name = rs.getString("username");
				String message = rs.getString("message");
				int id = rs.getInt("id");
				Tweets t = new Tweets(id,message,name);
				tweetList.add(t);
			}
		}
		catch (SQLException e) {
			System.out.println("\nGet the Followers Tweet List failed..!/n");
			e.printStackTrace();
		}
		return tweetList;
	}

	public List<Tweets> getTweet(String userName) {
		String query = "SELECT * FROM Tweets WHERE username = ?";
		List<Tweets> tweetList = new ArrayList<>();
		try{
			Connection conn = DBConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setString(1, userName);
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next()) {
				String message = rs.getString("message");
				int id = rs.getInt("id");
				Tweets t = new Tweets(id,message);
				tweetList.add(t);
			}
		}
		catch (SQLException e) {
			System.out.println("\nGet the Tweet List failed..!/n");
			e.printStackTrace();
		}
		return tweetList;
	}

	public boolean deleteTweet(String userName, int id) {
		String query = "DELETE FROM Tweets WHERE username = ? AND id = ?";
		try{
			Connection conn = DBConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setString(1, userName);
			pstmt.setInt(2, id);
			int row = pstmt.executeUpdate();
			return row > 0;
		}
		catch (SQLException e) {
			System.out.println("\nPost Tweet Request is failed..!/n");
			e.printStackTrace();
		}
		return false;
	}

	public boolean postTweet(Tweets tweet) {
		String query = "INSERT INTO Tweets(username,message) VALUE(?,?)";
		try{ 
			Connection conn = DBConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setString(1, tweet.getUserName());
			pstmt.setString(2, tweet.getMessage());
			int row = pstmt.executeUpdate();
			return row > 0;
		}
		catch (SQLException e) {
			System.out.println("\nPost Tweet Request is failed..!/n");
			e.printStackTrace();
		}
		return false;
	}

}
