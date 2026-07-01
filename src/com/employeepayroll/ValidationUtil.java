package com.employeepayroll;

public class ValidationUtil {
	
	public static boolean validEmployeeId(String id) {
		    return id.matches("EMP\\d{4}");
		    
	}
	public static boolean validEmail(String email) {
	    return email.matches("^[A-Z a-z 0-9.+-_]+@[A-Z a-z 0-9.+-_]+$");
	    
     
	}
	public static boolean validPhoneNumber(String number) {
		  return  number.matches("^[6-9]\\d{9}$");
		  
	}
	public static boolean validatePhone(String phone) {
		// TODO Auto-generated method stub
		return false;
	}

}

