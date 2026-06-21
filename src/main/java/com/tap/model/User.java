package com.tap.model;

import java.sql.Timestamp;



public class User {
	
	
	private int UserId;
	private String userName;
	private String Password;
	private String Email;
	private String Adress;
	private String Role;
	private Timestamp CreatedDate;
	private Timestamp LastLoginDate;
	
	
    public User() {
    	
    }
    
    
	public User(int userId, String userName, String password, String email, String adress, String role,
			Timestamp createdDate, Timestamp lastLoginDate) {
		super();
		UserId = userId;
		this.userName = userName;
		Password = password;
		Email = email;
		Adress = adress;
		Role = role;
		CreatedDate = createdDate;
		LastLoginDate = lastLoginDate;
	}


	public User(String userName, String password, String email, String adress, String role) {
		super();
		this.userName = userName;
		Password = password;
		Email = email;
		Adress = adress;
		Role = role;
	}
	




	public int getUserId() {
		return UserId;
	}


	public void setUserId(int userId) {
		UserId = userId;
	}


	public String getUserName() {
		return userName;
	}


	public void setUserName(String userName) {
		this.userName = userName;
	}


	public String getPassword() {
		return Password;
	}


	public void setPassword(String password) {
		Password = password;
	}


	public String getEmail() {
		return Email;
	}


	public void setEmail(String email) {
		Email = email;
	}


	public String getAdress() {
		return Adress;
	}


	public void setAdress(String adress) {
		Adress = adress;
	}


	public String getRole() {
		return Role;
	}


	public void setRole(String role) {
		Role = role;
	}


	public Timestamp getCreatedDate() {
		return CreatedDate;
	}


	public void setCreatedDate(Timestamp createdDate) {
		CreatedDate = createdDate;
	}


	public Timestamp getLastLoginDate() {
		return LastLoginDate;
	}


	public void setLastLoginDate(Timestamp lastLoginDate) {
		LastLoginDate = lastLoginDate;
	}
	
	


	@Override
	public String toString() {
		return "User [UserId=" + UserId + ", userName=" + userName + ", Password=" + Password + ", Email=" + Email
				+ ", Adress=" + Adress + ", Role=" + Role + ", CreatedDate=" + CreatedDate + ", LastLoginDate="
				+ LastLoginDate + "]";
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
