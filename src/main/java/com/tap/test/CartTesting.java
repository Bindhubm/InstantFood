package com.tap.test;

import java.util.List;
import java.util.Scanner;

import com.tap.daoimpli.CartDaoImplementation;
import com.tap.model.Cart;

public class CartTesting {

	public static void main(String[] args) {

//		//add
      Scanner sc = new Scanner(System.in);
//
//		System.out.println("Enter User Id");
//
//		int userId = sc.nextInt();
//
//		Cart c = new Cart(userId);
//
//		CartDaoImplementation cdao =
//				new CartDaoImplementation();
//
//		cdao.addCart(c);
//
//		System.out.println("Cart Added Successfully");
//		
//		//delete
//		System.out.println("Enter Cart Id");
//
//		int id = sc.nextInt();
//
//		cdao.deleteCart(id);
//
//		System.out.println("Cart Deleted Successfully");
		
		//get
//		CartDaoImplementation cdao =
//				new CartDaoImplementation();
//
//		System.out.println("Enter Cart Id");
//
//		int id = sc.nextInt();
//
//		Cart c = cdao.getCart(id);
//
//		if(c != null) {
//
//			System.out.println(c);
//		}
//		else {
//
//			System.out.println("Cart Not Found");
//		}
      
      
      //getall
//      CartDaoImplementation cdao =
//    			new CartDaoImplementation();
//
//    	List<Cart> list = cdao.getAllCart();
//
//    	for(Cart c : list) {
//
//    		System.out.println(c);
//    	}
//		
      //update
      CartDaoImplementation cdao =
    			new CartDaoImplementation();

    	System.out.println("Enter Cart Id");

    	int id = sc.nextInt();

    	Cart c = cdao.getCart(id);

    	if(c != null) {

    		System.out.println(c);

    		System.out.println("Enter New User Id");

    		int userId = sc.nextInt();

    		c.setUserId(userId);

    		cdao.updateCart(c);

    		System.out.println("Cart Updated Successfully");
    	}
    	else {

    		System.out.println("Cart Not Found");
    	}
}

}
