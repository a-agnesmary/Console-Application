package com.tweeter.view;

import java.util.List;
import java.util.Scanner;

import com.tweeter.repository.dao.TweetDAO;
import com.tweeter.repository.dto.Tweets;

public class TweetView {

	private static final Scanner SCANNER = new Scanner(System.in);
	private static final TweetDAO dao = new TweetDAO();

	public void showMenu(String username) {
		while(true) {
			System.out.println("\n## Tweet Menu ##\n");
			System.out.println("1. Post Tweet");
			System.out.println("2. Delete Tweet");
			System.out.println("3. View My tweets");
			System.out.println("4. View Follower Tweet");
			System.out.println("5. Back");
			int ch = SCANNER.nextInt();
			SCANNER.nextLine();
			switch(ch) {
				case 5:
					return;
				case 1:
					postTweet(username);
					break;
				case 2:
					deleteTweet(username);
					break;
				case 3:
					viewTweet(username);
					break;
				case 4:
					followersTweet(username);
					break;
				default:
					System.out.println("\nInvalid choice..!!");
			}
		}
	}

	private void followersTweet(String username) {
		List<Tweets> tweetsList = dao.getFollowersTweet(username);
		System.out.println("**** Followers Tweet ****");
		for(Tweets t : tweetsList) {
			System.out.println("Username : "+t.getUserName()+"\n"+"Message : "+t.getMessage()+"\n"
					+"Time : "+t.getTimestamp()+"\n");
		}
	}

	private void viewTweet(String username) {
		List<Tweets> tweetsList = dao.getTweet(username);
		System.out.println("**** View Tweet ****");
		for(Tweets t : tweetsList) {
			System.out.println(t);
		}
	}

	private void deleteTweet(String username) {
		System.out.println("Enter the Tweet id : ");
		int id = SCANNER.nextInt();
		if(dao.deleteTweet(username,id))
			System.out.println("\nTweet Deleted Successfully..!!\n");
	}

	private void postTweet(String username) {
		System.out.print("Enter your tweet : ");
		String message = SCANNER.nextLine();
		Tweets tweet = new Tweets(username,message);
		if(dao.postTweet(tweet)) {
			System.out.println("Tweet posted Successfully..!\n");
		}
		else {
			System.out.println("Failed at post tweet..!!\n");
		}
	}

}
