package com.tap.test;

import java.util.List;
import java.util.Scanner;

import com.tap.daoimpli.OrderItemDaoImplementation;
import com.tap.model.OrderItem;

public class OrderItemTesting {

	public static void main(String[] args) {


		Scanner sc = new Scanner(System.in);

		//		 to add
		//		System.out.println("Enter Order Id");
		//		int orderId = sc.nextInt();
		//
		//		System.out.println("Enter Menu Id");
		//		int menuId = sc.nextInt();
		//
		//		System.out.println("Enter Quantity");
		//		int quantity = sc.nextInt();
		//
		//		System.out.println("Enter Item Total");
		//		double itemTotal = sc.nextDouble();
		//
		//		OrderItem oi = new OrderItem(
		//				orderId,
		//				menuId,
		//				quantity,
		//				itemTotal);
		//
		//		OrderItemDaoImplementation oidao =
		//				new OrderItemDaoImplementation();
		//
		//		oidao.addOrderItem(oi);
		//
		//		System.out.println("Order Item Added Successfully");


		//to delete
//		OrderItemDaoImplementation oidao =
//		new OrderItemDaoImplementation();
//
//		System.out.println("Enter OrderItem Id");
//
//		int id = sc.nextInt();
//
//		oidao.deleteOrderItem(id);
//
//		System.out.println("Order Item Deleted Successfully");
		
		
		// to get
//		OrderItemDaoImplementation oidao =
//				new OrderItemDaoImplementation();
//
//		System.out.println("Enter OrderItem Id");
//
//		int id = sc.nextInt();
//
//		OrderItem oi = oidao.getOrderItem(id);
//
//		System.out.println(oi);
		
		
		//to get all
//		OrderItemDaoImplementation oidao = 	new OrderItemDaoImplementation();
//		List<OrderItem> list = oidao.getAllOrderItem();
//
//		for(OrderItem oi : list) {
//
//			System.out.println(oi);
//		}
//		
		
		//to update
		OrderItemDaoImplementation oidao =
				new OrderItemDaoImplementation();

		System.out.println("Enter OrderItem Id");

		int id = sc.nextInt();

		OrderItem oi = oidao.getOrderItem(id);

		if(oi != null) {

			System.out.println(oi);

			System.out.println("Enter New Quantity");

			int quantity = sc.nextInt();

			oi.setQuantity(quantity);

			oidao.updateOrderItem(oi);

			System.out.println("Order Item Updated Successfully");
		}
		else {

			System.out.println("Order Item Not Found");
		}
		
	}

}
