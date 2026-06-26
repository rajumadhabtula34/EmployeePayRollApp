package com.employeepayroll;

import java.util.Base64;

public class UserAccount {
	
	private String username;
	private String encryptedpassword;
	public UserAccount(String username,String encryptedpassword) {
		// TODO Auto-generated constructor stub
		this.username=username;
		this.encryptedpassword=encryptedpassword(encryptedpassword);
	}
	private String encryptedpassword(String encryptedpassword) {
		// TODO Auto-generated method stub
		
		return Base64.getEncoder().encodeToString(encryptedpassword.getBytes());
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getEncryptedpassword() {
		return encryptedpassword;
	}
	public void setEncryptedpassword(String encryptedpassword) {
		this.encryptedpassword = encryptedpassword;
	}
	@Override
	public String toString() {
		return "UserAccount [username=" + username + ", encryptedpassword=" + encryptedpassword + "]";
	}
	
	

}
