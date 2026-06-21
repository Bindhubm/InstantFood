package com.tap.test;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

import com.tap.daoimpli.RestaurantDaoImplementation;
import com.tap.model.Restaurant;
import com.tap.utility.DBConnection;

public class RestaurantTesting {
	
	public static void main(String [] args) {
		
		
		Scanner sc = new Scanner(System.in);
		
		
		// add restaurant
//		System.out.println("Enter Restaurant Name");
//		String name = sc.nextLine();
//
//		System.out.println("Enter Cuisine Type");
//		String cuisine = sc.nextLine();
//
//		System.out.println("Enter Delivery Time");
//		int deliveryTime = sc.nextInt();
//		sc.nextLine();
//
//		System.out.println("Enter Address");
//		String address = sc.nextLine();
//
//		System.out.println("Enter Rating");
//		double rating = sc.nextDouble();
//		sc.nextLine();
//
//		System.out.println("Enter Active Status");
//		String active = sc.nextLine();
//
//		System.out.println("Enter Image Path");
//		String image = sc.nextLine();
//		
//		
//		RestaurantDaoImplementation rdao = new RestaurantDaoImplementation();
//		Restaurant r = new Restaurant(name, cuisine, deliveryTime, address, rating, active, image);
//		rdao.addRestaurant(r);
//		System.out.println("Added successfully");

              // delete rest
//		RestaurantDaoImplementation rdao =
//				new RestaurantDaoImplementation();
//
//		System.out.println("Enter Restaurant Id");
//
//		int id = sc.nextInt();
//
//		rdao.deleteRestaurant(id);
//
//		System.out.println("Restaurant Deleted Successfully");
		
		
		
		//get rest
//		RestaurantDaoImplementation rdao =
//				new RestaurantDaoImplementation();
//
//		System.out.println("Enter Restaurant Id");
//
//		int id = sc.nextInt();
//
//		Restaurant r = rdao.getRestaurant(id);
//
//		System.out.println(r);
		
		
		//getAll rest
//		
//		RestaurantDaoImplementation rdao =
//				new RestaurantDaoImplementation();
//
//		List<Restaurant> list =
//				rdao.getAllRestaurant();
//
//		for(Restaurant r : list) {
//
//			System.out.println(r);
//		}
		
		
		//to update rest
		RestaurantDaoImplementation rdao =
				new RestaurantDaoImplementation();

//		System.out.println("Enter Restaurant Id");
//
//		int id = sc.nextInt();
//		sc.nextLine();
//
//		Restaurant r = rdao.getRestaurant(id);
//
//		if(r != null) {
//
//			System.out.println("Restaurant Found");
//			System.out.println(r);
//
//			System.out.println("Enter New Address");
//			String address = sc.nextLine();
//
//			r.setAddress(address);
//
//			rdao.updateRestaurant(r);
//
//			System.out.println("Restaurant Updated Successfully");
//		}
//		else {
//
//			System.out.println("Restaurant Not Found");
//		}
		
		
		
		List<Restaurant> list =
		        rdao.getAllRestaurant();

		for(Restaurant r : list) {
		    System.out.println(r);
		}
	
		
		
		
	}

}
