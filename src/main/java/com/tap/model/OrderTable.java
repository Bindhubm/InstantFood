package com.tap.model;

import java.sql.Timestamp;

public class OrderTable {
	
	
	private int OrderId;
	private int UserId;
	private int RestaurantId;
	private Timestamp OrderDate;
	private double TotalAmount;
	private String Status;
	private String PaymentMode;
	
	
	public OrderTable() {
	}
	
	
	public OrderTable(int orderId, int userId, int restaurantId, Timestamp orderDate, double totalAmount, String status,
			String paymentMode) {
		super();
		OrderId = orderId;
		UserId = userId;
		RestaurantId = restaurantId;
		OrderDate = orderDate;
		TotalAmount = totalAmount;
		Status = status;
		PaymentMode = paymentMode;
	}


	public OrderTable(int userId, int restaurantId, double totalAmount, String status, String paymentMode) {
		super();
		UserId = userId;
		RestaurantId = restaurantId;
		TotalAmount = totalAmount;
		Status = status;
		PaymentMode = paymentMode;
	}


	public int getOrderId() {
		return OrderId;
	}


	public void setOrderId(int orderId) {
		OrderId = orderId;
	}


	public int getUserId() {
		return UserId;
	}


	public void setUserId(int userId) {
		UserId = userId;
	}


	public int getRestaurantId() {
		return RestaurantId;
	}


	public void setRestaurantId(int restaurantId) {
		RestaurantId = restaurantId;
	}


	public Timestamp getOrderDate() {
		return OrderDate;
	}


	public void setOrderDate(Timestamp orderDate) {
		OrderDate = orderDate;
	}


	public double getTotalAmount() {
		return TotalAmount;
	}


	public void setTotalAmount(double totalAmount) {
		TotalAmount = totalAmount;
	}


	public String getStatus() {
		return Status;
	}


	public void setStatus(String status) {
		Status = status;
	}


	public String getPaymentMode() {
		return PaymentMode;
	}


	public void setPaymentMode(String paymentMode) {
		PaymentMode = paymentMode;
	}


	@Override
	public String toString() {
		return "OrderTable [OrderId=" + OrderId + ", UserId=" + UserId + ", RestaurantId=" + RestaurantId
				+ ", OrderDate=" + OrderDate + ", TotalAmount=" + TotalAmount + ", Status=" + Status + ", PaymentMode="
				+ PaymentMode + "]";
	}
	
	
	
	

}
