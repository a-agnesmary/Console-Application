package com.tweeter.repository.dao;

import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.tweeter.repository.RequestStatus;
import com.tweeter.repository.db.DBConnection;
import com.tweeter.repository.dto.FollowRequest;

public class FollowRequestDAO {
	public List<FollowRequest> viewSendRequests(String userName) {
		String query = "SELECT receiverName, status FROM FollowRequest WHERE senderName = ? AND status NOT IN ('ACCEPT', 'UNFOLLOW')\r\n"
				+ "";
		List<FollowRequest> requestList = new ArrayList<>();
		try{
			Connection conn = DBConnection.getConnection(); 
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setString(1, userName);
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				String receiverName = rs.getString("receiverName");
				String status = rs.getString("status");
				FollowRequest fr = new FollowRequest(receiverName, RequestStatus.valueOf(status));
				requestList.add(fr);
			}
		} catch (SQLException e) {
			System.out.println("\nGet the Request List failed..!\n");
			e.printStackTrace();
		}
		return requestList;
	}

	public List<FollowRequest> viewReceiveRequests(String userName) {
		String query = "SELECT senderName, status FROM FollowRequest WHERE receiverName = ? AND status = 'PENDING'";
		List<FollowRequest> requestList = new ArrayList<>();
		try{
			Connection conn = DBConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setString(1, userName);
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				String sender = rs.getString("senderName");
				FollowRequest fr = new FollowRequest(sender, userName);
				requestList.add(fr);
			}
		} catch (SQLException e) {
			System.out.println("\nGet the Request List failed..!\n");
			e.printStackTrace();
		}
		return requestList;
	}

	public void sendFollowRequest(String senderName, String receiverName) {
		String checkQuery = "SELECT status FROM FollowRequest WHERE senderName = ? AND receiverName = ?";
		String insertQuery = "INSERT INTO FollowRequest(senderName, receiverName) VALUES(?, ?)";
		String updateQuery = "UPDATE FollowRequest SET status = 'PENDING' WHERE senderName = ? AND receiverName = ?";

		try {
			Connection conn = DBConnection.getConnection();
			PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
			checkStmt.setString(1, senderName);
			checkStmt.setString(2, receiverName);
			ResultSet rs = checkStmt.executeQuery();
			if (rs.next()) {
				String status = rs.getString("status");
				if ("ACCEPT".equals(status)) {
					System.out.println("Already following " + receiverName);
				} else if ("PENDING".equals(status)) {
					System.out.println("Follow request already sent to " + receiverName);
				}
				// Re-send request
				else if ("REJECT".equals(status) || "UNFOLLOW".equals(status)) {
					PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
					updateStmt.setString(1, senderName);
					updateStmt.setString(2, receiverName);
					updateStmt.executeUpdate();
					System.out.println("Follow request re-sent to " + receiverName);
				}
			} else {
				PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
				insertStmt.setString(1, senderName);
				insertStmt.setString(2, receiverName);
				insertStmt.executeUpdate();
				System.out.println("Follow request sent to " + receiverName);
			}

		} catch (SQLException e) {
			if (e.getMessage().contains("Duplicate entry")) {
				System.out.println("Duplicate request. Already exists.");
			} else {
				System.out.println("User does not exist. Please check receiver username. OR other FK violations");
			}
		}
	}

	public boolean acceptFollowRequest(String receiverName, String senderName) {
		String updateQuery = "UPDATE FollowRequest SET status = 'ACCEPT' WHERE senderName = ? AND receiverName = ? AND status = 'PENDING'";

		try{
			Connection conn = DBConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(updateQuery);

			pstmt.setString(1, receiverName);
			pstmt.setString(2, senderName);

			int row = pstmt.executeUpdate();
			System.out.println(" accept "+row);
			return row > 0;

		} catch (SQLException e) {
			System.out.println("\n Failed at accept follow request..\n");
			e.printStackTrace();
		}
		return false;
	}

	public boolean unfollowUser(String userName, String receiver) {
		String query = "UPDATE FollowRequest SET status = 'UNFOLLOW' WHERE senderName = ? AND receiverName = ?";
		try{
			Connection conn = DBConnection.getConnection(); 
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setString(1, userName);
			pstmt.setString(2, receiver);
			int row = pstmt.executeUpdate();
			return row > 0;
		} catch (SQLException e) {
			System.out.println("\nUnfollow request is failed..!/n");
			e.printStackTrace();
		}
		return false;
	}

}
