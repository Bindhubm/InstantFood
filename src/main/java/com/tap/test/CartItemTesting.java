package com.tap.test;

import java.util.List;
import java.util.Scanner;

import com.tap.daoimpli.CartItemDaoImplimentation;
import com.tap.model.CartItem;

public class CartItemTesting {

	public static void main(String[] args) {

		
		
		Scanner sc = new Scanner(System.in);
		
		//add
//		System.out.println("Enter Cart Id");
//		int cartId = sc.nextInt();
//
//		System.out.println("Enter Menu Id");
//		int menuId = sc.nextInt();
//
//		System.out.println("Enter Quantity");
//		int quantity = sc.nextInt();
//
//		System.out.println("Enter Total Price");
//		double totalPrice = sc.nextDouble();
//
//		CartItem ci = new CartItem(
//				cartId,
//				menuId,
//				quantity,
//				totalPrice);
//
//		CartItemDaoImplimentation cidao =
//				new CartItemDaoImplimentation();
//
//		cidao.addCartItem(ci);
//
//		System.out.println("Cart Item Added Successfully");
		
		
		//delete
//		CartItemDaoImplimentation cidao =
//				new CartItemDaoImplimentation();
//
//		System.out.println("Enter CartItem Id");
//
//		int id = sc.nextInt();
//
//		CartItem ci = cidao.getCartItem(id);
//
//		if(ci != null) {
//
//			System.out.println(ci);
//
//			cidao.deleteCartItem(id);
//
//			System.out.println("CartItem Deleted Successfully");
//		}
//		else {
//
//			System.out.println("CartItem Not Found");
//		}
		
		
		//update
//		CartItemDaoImplimentation cidao =
//				new CartItemDaoImplimentation();
//
//		System.out.println("Enter CartItem Id");
//
//		int id = sc.nextInt();
//
//		CartItem ci = cidao.getCartItem(id);
//
//		if(ci != null) {
//
//			System.out.println(ci);
//
//			System.out.println("Enter New Quantity");
//
//			int quantity = sc.nextInt();
//
//			ci.setQuantity(quantity);
//
//			cidao.updateCartItem(ci);
//
//			System.out.println("CartItem Updated Successfully");
//		}
//		else {
//
//			System.out.println("CartItem Not Found");
//		}
//		
		
		//get
//		CartItemDaoImplimentation cidao =
//				new CartItemDaoImplimentation();
//
//		System.out.println("Enter CartItem Id");
//
//		int id = sc.nextInt();
//
//		CartItem ci = cidao.getCartItem(id);
//
//		if(ci != null) {
//
//			System.out.println(ci);
//		}
//		else {
//
//			System.out.println("CartItem Not Found");
//		}
		
		//getall
		CartItemDaoImplimentation cidao =
				new CartItemDaoImplimentation();

		List<CartItem> list =
				cidao.getAllCartItem();

		for(CartItem ci : list) {

			System.out.println(ci);
		}
		
	}

}
