package com.tweeter.view;

import java.util.Scanner;

public class HomePageView {
	private static final Scanner SCANNER = new Scanner(System.in);
	private static final UserView userObj = new UserView();

	public void homeMenu() {
		while (true) {
			System.out.println("\n*** Tweets Management System ***\n");
			System.out.println("1. Login");
			System.out.println("2. Registeration");
			System.out.println("3. Exit");
			System.out.print("\nEnter the choice : ");
			int choice = SCANNER.nextInt();
			SCANNER.nextLine();

			if (choice == 3) {
				System.out.println("\nThank you for using Tweets Management System...!!");
				return;
			} 
			else if (choice == 2) {
				userObj.registerUser();
			} 
			else if (choice == 1) {
				userObj.loginUser();
			} 
			else {
				System.out.println("Invalid Choice...!/n");
			}
		}
	}
}
