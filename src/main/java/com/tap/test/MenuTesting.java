package com.tap.test;

import java.util.List;
import java.util.Scanner;

import com.tap.daoimpli.MenuDaoImplementation;
import com.tap.model.Menu;

public class MenuTesting {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);


		//		to add
		//		System.out.println("Enter Restaurant Id");
		//		int restaurantId = sc.nextInt();
		//		sc.nextLine();
		//
		//		System.out.println("Enter Item Name");
		//		String itemName = sc.nextLine();
		//
		//		System.out.println("Enter Description");
		//		String description = sc.nextLine();
		//
		//		System.out.println("Enter Price");
		//		double price = sc.nextDouble();
		//		sc.nextLine();
		//
		//		System.out.println("Is Available");
		//		String available = sc.nextLine();
		//
		//		System.out.println("Enter Rating");
		//		double rating = sc.nextDouble();
		//		sc.nextLine();
		//
		//		System.out.println("Enter Image Path");
		//		String image = sc.nextLine();
		//
		//		Menu m = new Menu(
		//				restaurantId,
		//				itemName,
		//				description,
		//				price,
		//				available,
		//				rating,
		//				image);
		//
		//		MenuDaoImplementation mdao = new MenuDaoImplementation();
		//
		//		mdao.addMenu(m);
		//
		//		System.out.println("Menu Added Successfully");



		//get menu

		//		MenuDaoImplementation mdao =
		//				new MenuDaoImplementation();
		//
		//		System.out.println("Enter Menu Id");
		//
		//		int id = sc.nextInt();
		//
		//		Menu m = mdao.getMenu(id);
		//
		//		System.out.println(m);
		//		


		//getAll
//		MenuDaoImplementation mdao =
//		new MenuDaoImplementation();
//
//		List<Menu> list = mdao.getAllMenu();
//
//		for(Menu m : list) {
//
//			System.out.println(m);
//		}
		
		
		//to update
//		MenuDaoImplementation mdao =
//				new MenuDaoImplementation();
//
//		System.out.println("Enter Menu Id");
//
//		int id = sc.nextInt();
//		sc.nextLine();
//
//		Menu m = mdao.getMenu(id);
//
//		if(m != null) {
//
//			System.out.println(m);
//
//			System.out.println("Enter New Price");
//
//			double price = sc.nextDouble();
//
//			m.setPrice(price);
//
//			mdao.updateMenu(m);
//
//			System.out.println("Menu Updated Successfully");
//		}
//		else {
//
//			System.out.println("Menu Not Found");
//		}
		
		
		// to delete
		MenuDaoImplementation mdao =
				new MenuDaoImplementation();

//		System.out.println("Enter Menu Id");
//
//		int id = sc.nextInt();
//
//		Menu m = mdao.getMenu(id);
//
//		if(m != null) {
//
//			System.out.println("Menu Found:");
//			System.out.println(m);
//
//			mdao.deleteMenu(id);
//
//			System.out.println("Menu Deleted Successfully");
//		}
//		else {
//
//			System.out.println("Menu Not Found");
//		}
		
		
		List<Menu> list =
		        mdao.getAllMenu();

		for(Menu m : list) {
		    System.out.println(m);
		}
	}


}


