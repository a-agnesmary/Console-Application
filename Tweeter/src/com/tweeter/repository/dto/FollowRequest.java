package com.tweeter.repository.dto;

import com.tweeter.repository.RequestStatus;

public class FollowRequest {
	private String senderUserName;
	private String receiverUserName;
	private RequestStatus status;
	
	public FollowRequest(String receiverName, RequestStatus status) {
		this.receiverUserName = receiverName;
		this.status = status;
	}
	public FollowRequest(String sender,String receiver) {
		this.senderUserName = sender;
		this.receiverUserName = receiver;
	}
	public String getSenderUserName() {
		return senderUserName;
	}
	public void setSenderUserName(String senderUserName) {
		this.senderUserName = senderUserName;
	}
	public String getReceiverUserName() {
		return receiverUserName;
	}
	public void setReceiverUserName(String receiverUserName) {
		this.receiverUserName = receiverUserName;
	}
	public RequestStatus getStatus() {
		return status;
	}
	public void setStatus(RequestStatus status) {
		this.status = status;
	}
	
	@Override
	public String toString() {
		return "UserName : "+receiverUserName+"\n"+"Status : "+status+"\n";
	}
}
