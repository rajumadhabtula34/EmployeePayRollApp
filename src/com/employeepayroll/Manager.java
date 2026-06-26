package com.employeepayroll;

public class Manager extends User {

	public Manager(String username, String password) {
		super(username, password);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean authenticate(String username, String password) {
		// TODO Auto-generated method stub
		return this.username.equals(username)&&this.password.equals(password);
	}

}
