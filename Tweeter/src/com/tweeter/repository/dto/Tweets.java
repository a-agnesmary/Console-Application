package com.tweeter.repository.dto;

import java.time.LocalDateTime;

public class Tweets {
	private int id;
	private String userName;
	private String message;
	private LocalDateTime timestamp;
	
	public Tweets(String userName, String message) {
		this.message = message;
		this.userName = userName;
	}
	public Tweets(int id, String message) {
		this.id = id;
		this.message = message;
	}
	public Tweets(int id, String message, String name) {
		this.userName = name;
		this.id = id;
		this.message = message;
	}
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	@Override
	public String toString() {
		return "Id : "+id+"\n"+
				"Message : "+message+"\n";
	}
}
