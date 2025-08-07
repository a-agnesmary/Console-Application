package com.tweeter.util;

public class Util {
	public static boolean isWeakPassword(String password) {
		if (password.length() <= 7) {
			System.out.println("\nEnter minimum 8 characters...\n");
			return true;
		}
		boolean upperCase = false;
		boolean lowerCase = false;
		boolean digit = false;
		boolean splCharacter = false;

		for (char ch : password.toCharArray()) {
			if (ch >= 'a' && ch <= 'z') {
				lowerCase = true;
			} 
			else if (ch >= 'A' && ch <= 'Z') {
				upperCase = true;
			} 
			else if (ch >= '0' && ch <= '9') {
				digit = true;
			} 
			else {
				splCharacter = true;
			}
		}
		if (upperCase && lowerCase && digit && splCharacter) {
			return false;
		} 
		else {
			System.out.println("\nPlease Enter Strong password...!!\n");
			return true;
		}
	}
}

