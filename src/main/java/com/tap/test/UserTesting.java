package com.tap.test;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

import com.tap.daoimpli.UserDaoImplementation;
import com.tap.model.User;
import com.tap.utility.DBConnection;

public class UserTesting {

	public static void main(String[] args) {
		// Connection connection = DBConnection.getConnection();
		// System.out.println("connection is created");

		// ADD USER
		Scanner sc = new Scanner(System.in);
		//		System.out.println("enter the user name");
		//		String Username = sc.next();
		//		System.out.println("enter the password");
		//		String Password = sc.next();
		//		System.out.println("enter the Email");
		//		String Email = sc.next();
		//		System.out.println("enter the Adress");
		//		String Adress = sc.next();
		//		System.out.println("enter the Role");
		//		String Role = sc.next();
		//		
		//		User u = new User(Username, Password, Email, Adress, Role);
		//		
		//		DaoImplementation udao = new DaoImplementation();
		//		udao.addUser(u);
		//		System.out.println("user added");


		//getuser
		//	DaoImplementation udao = new DaoImplementation();
		//	User u1 = udao.getUser(1);
		//	User u2 = udao.getUser(2);
		//	System.out.println(u1);
		//	System.out.println(u2);


		//getAlluser
		//		DaoImplementation udao = new DaoImplementation();
		//		List<User> alluser = udao.getAllUser();
		//		
		//		for (User user : alluser) {
		//			System.out.println(user);
		//			
		//		}


		//update user
		//		UserDaoImplementation udao = new UserDaoImplementation();
		//		System.out.println("enter the user id");
		//		int id = sc.nextInt();
		//     	User u = udao.getUser(1);
		//     	System.out.println(u);
		//     	
		//     	u.setAdress("mysore");
		//     	udao.updateUser(u);
		//     	System.out.println(u);
		//		

		//delete user
		UserDaoImplementation udao = new UserDaoImplementation();
		System.out.println("enter the user id to delete");
		int id = sc.nextInt();
		User u = udao.getUser(id);
		System.out.println(u);
		udao.delete(u);
		System.out.println("User Deleted Successfully");

		












	}

}
