package com.tap.test;

import java.util.List;
import java.util.Scanner;

import com.tap.daoimpli.OrderTableDaoImplimentation;
import com.tap.model.OrderTable;

public class OrderTableTesting {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		
		//to add
//		System.out.println("Enter User Id");
//		int userId = sc.nextInt();
//
//		System.out.println("Enter Restaurant Id");
//		int restaurantId = sc.nextInt();
//
//		System.out.println("Enter Total Amount");
//		double totalAmount = sc.nextDouble();
//		sc.nextLine();
//
//		System.out.println("Enter Status");
//		String status = sc.nextLine();
//
//		System.out.println("Enter Payment Mode");
//		String paymentMode = sc.nextLine();
//
//		OrderTable o = new OrderTable(
//				userId,
//				restaurantId,
//				totalAmount,
//				status,
//				paymentMode);
//
//		OrderTableDaoImplimentation odao =
//				new OrderTableDaoImplimentation();
//
//		odao.addOrder(o);
//
//		System.out.println("Order Added Successfully");
		
		
		//to delete
//		OrderTableDaoImplimentation odao =
//				new OrderTableDaoImplimentation();
//
//		System.out.println("Enter Order Id");
//
//		int id = sc.nextInt();
//
//		odao.deleteOrder(id);
//
//		System.out.println("Order Deleted Successfully");
		
		
		//to update
//				OrderTableDaoImplimentation odao =
//				new OrderTableDaoImplimentation();
//
//		System.out.println("Enter Order Id");
//
//		int id = sc.nextInt();
//		sc.nextLine();
//
//		OrderTable o = odao.getOrder(id);
//
//		if(o != null) {
//
//			System.out.println(o);
//
//			System.out.println("Enter New Status");
//
//			String status = sc.nextLine();
//
//			o.setStatus(status);
//
//			odao.updateOrder(o);
//
//			System.out.println("Order Updated Successfully");
//		}
//		else {
//
//			System.out.println("Order Not Found");
//		}
		
		//to get
//		OrderTableDaoImplimentation odao =
//				new OrderTableDaoImplimentation();
//
//		System.out.println("Enter Order Id");
//
//		int id = sc.nextInt();
//
//		OrderTable o = odao.getOrder(id);
//
//		if(o != null) {
//
//			System.out.println(o);
//		}
//		else {
//
//			System.out.println("Order Not Found");
//		}
//		
		
		//to getall
		
		OrderTableDaoImplimentation odao =
				new OrderTableDaoImplimentation();

		List<OrderTable> list =
				odao.getAllOrder();

		for(OrderTable o : list) {

			System.out.println(o);
		}
		
		
	}
	}


