package com.tweeter.repository.dto;

import java.time.LocalDate;

public class Users {
	private String userName;
	private String name;
	private String password;
	private Long phoneNumber;
	private LocalDate DOB;
	
	public Users(String name, String username, String password, Long phoneNumber, LocalDate dob) {
		this.userName = username;
		this.name = name;
		this.password = password;
		this.phoneNumber = phoneNumber;
		this.DOB = dob;
	}
	
	public Users(String username, String name) {
		this.userName = username;
		this.name = name;
	}

	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Long getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(Long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public LocalDate getDOB() {
		return DOB;
	}
	public void setDOB(LocalDate dOB) {
		DOB = dOB;
	}
	
	@Override
	public String toString() {
		return "Username : "+userName+"\n"+
				"Name : "+name;
	}
}
