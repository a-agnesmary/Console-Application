package com.tweeter.view;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import com.tweeter.repository.dao.FollowRequestDAO;
import com.tweeter.repository.dao.UserDAO;
import com.tweeter.repository.dto.FollowRequest;
import com.tweeter.repository.dto.Users;
import com.tweeter.util.Util;

public class UserView {
	private static final Scanner SCANNER = new Scanner(System.in);
	private static final UserDAO userdao = new UserDAO();
	private static final FollowRequestDAO followDAO = new FollowRequestDAO();

	public void registerUser() {
		System.out.println("*** User registeration ***");
		System.out.print("Enter your Name : ");
		String name = SCANNER.nextLine();
		String username = getTheUserName();
		String password = getStrongPassword();
		System.out.print("Enter the Phone number : ");
		Long phoneNumber = SCANNER.nextLong();
		SCANNER.nextLine();
		LocalDate dob = getTheDOB();
		
		Users user = new Users(name,username,password,phoneNumber,dob);
		if(userdao.userRegistration(user)) {
			System.out.println("\n*** User Registered Successfully...!! ***\n");
			userMenu(username);
		}
		else {
			System.out.println("\n*** User Registeration Failed...!! ***\n");
		}
		return;
	}

	private String getStrongPassword() {
		while(true) {
			System.out.print("Enter the password : ");
			String password = SCANNER.nextLine();
			if(!Util.isWeakPassword(password)) {
				return password;
			}
		}
	}

	private String getTheUserName() {
		String username;
		while(true) {
			System.out.print("Enter the username : ");
			username = SCANNER.nextLine();
			if(!userdao.isAlreadyExistUserName(username)) {
				System.out.println("\nThis username already exit..Try again..!!");
			}
			else {
				break;
			}
		}
		return username;
	}

	private LocalDate getTheDOB() {
		while (true) {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
			System.out.print("Enter your DOB (dd-MM-yyyy): ");
			String date = SCANNER.nextLine();
			try {
				LocalDate dob = LocalDate.parse(date, formatter);
				return dob;
			} 
			catch (DateTimeParseException e) {
				System.out.println("\nInvalid date format! Please enter in dd-MM-yyyy format.");
			}
		}
	}

	public void loginUser() {
		System.out.print("Enter the username : ");
		String username = SCANNER.nextLine();
		System.out.print("Enter the password : ");
		String password = SCANNER.nextLine();
		if(userdao.checkUserLogin(username,password)){
			System.out.println("\nUser Login Successfully..!!\n");
			userMenu(username);
		}
		else {
			System.out.println("\nInvalid username or password..!!\n");
		}
	}
	
	public void userMenu(String username) {
		while(true) {
			System.out.println("\n## User Menu ##\n");
			System.out.println("1. View Followers List");
			System.out.println("2. View Following List");
			System.out.println("3. View Sent Requests");
			System.out.println("4. View Receive Requests");
			System.out.println("5. Show All the Users");
			System.out.println("6. Send Request to the User");
			System.out.println("7. Unfollow User");
			System.out.println("8. Tweets Menu");
			System.out.println("9. Back to Home");
			System.out.print("Enter the choice : ");
			int ch = SCANNER.nextInt();
			SCANNER.nextLine();
			
			switch(ch) {
				case 9:
					new HomePageView().homeMenu();
					return;
				case 1:
					List<Users> usersList = userdao.viewFollowers(username);
					System.out.println("\n***Follower List ***\n");
					showUsers(usersList);
					break;
				case 2:
					List<Users> usersList2 = userdao.viewFollowing(username);
					System.out.println("\n***Following List ***\n");
					showUsers(usersList2);
					break;
				case 3:
					List<FollowRequest> SendList = followDAO.viewSendRequests(username);
					showSendRequest(SendList);
					break;
				case 4:
					List<FollowRequest> ReceiveList = followDAO.viewReceiveRequests(username);
					showReceiveRequest(ReceiveList,username);
					break;
				case 5:
					List<Users> users = userdao.getAllUser(username);
					showUsers(users);
					break;
				case 6:
					System.out.print("Enter the following username : ");
					String receiver = SCANNER.nextLine();
					if(username.equals(receiver)) {
						System.out.println("\nYou can't follow yourself..!!\n");
					}
					else {
						followDAO.sendFollowRequest(username,receiver);
					}
					break;
				case 7:
					System.out.print("Enter the unfollow username : ");
					String name = SCANNER.nextLine();
					if(followDAO.unfollowUser(username,name)) {
						System.out.println("\nUnfollow user successfully..!!\n");
					}
					else {
						System.out.println("\nUnfollow user is not found..!!\n");
					}
					break;
				case 8:
					TweetView tweet = new TweetView();
					tweet.showMenu(username);
					break;
				default:
					System.out.println("\nInvalid choice..!!");
			}
		}
	}

	private void showSendRequest(List<FollowRequest> requestList) {
		System.out.println("\n***Follow Request List ***\n");
		for(FollowRequest fr : requestList) {
			System.out.println(fr);
		}
	}
	
	private void showReceiveRequest(List<FollowRequest> receiveList,String username) {
		System.out.println("\n***Follow Request List ***\n");
		if(receiveList.isEmpty()) {
			System.out.println("\nNot received any follow request..!!\n");
			return;
		}
		for(FollowRequest fr : receiveList) {
			System.out.println(fr.getSenderUserName());
		}
		System.out.println("Do you want Follow any user ? Y/N : ");
		char ch = SCANNER.nextLine().charAt(0);
		if(ch=='Y' || ch=='y'){
			System.out.print("Enter the follow request accept username : ");
			String name = SCANNER.nextLine();
			boolean flag = false;
			for(FollowRequest fr : receiveList) {
				if(fr.getSenderUserName().equals(name)) {
					flag = true;
					break;
				}
			}
			if(flag) {
				if(followDAO.acceptFollowRequest(name,username)) {
					System.out.println("\nAccept the request successfully..!!\n");
				}
			}
			else {
				System.out.println("\nUsername not exist in the list..\n");
			}
		}
		else if(ch=='N' || ch=='n') {
			return;
		}
		else {
			System.out.println("Invalid choice..!!");
			return;
		}
		
	}

	private void showUsers(List<Users> usersList) {
		for(Users u : usersList) {
			System.out.println(u);
		}
	}

}
