package com.tap.model;

public class OrderItem {
	
	private int OrderItemId;
	private int OrderId;
	private int MenuId;
	private int Quantity;
	private double ItemTotal;
	
	public OrderItem() {
		
	}
	

	public OrderItem(int orderId, int menuId, int quantity, double itemTotal) {
		super();
		OrderId = orderId;
		MenuId = menuId;
		Quantity = quantity;
		ItemTotal = itemTotal;
	}


	public OrderItem(int orderItemId, int orderId, int menuId, int quantity, double itemTotal) {
		super();
		OrderItemId = orderItemId;
		OrderId = orderId;
		MenuId = menuId;
		Quantity = quantity;
		ItemTotal = itemTotal;
	}

	public int getOrderItemId() {
		return OrderItemId;
	}

	public void setOrderItemId(int orderItemId) {
		OrderItemId = orderItemId;
	}

	public int getOrderId() {
		return OrderId;
	}

	public void setOrderId(int orderId) {
		OrderId = orderId;
	}

	public int getMenuId() {
		return MenuId;
	}

	public void setMenuId(int menuId) {
		MenuId = menuId;
	}

	public int getQuantity() {
		return Quantity;
	}

	public void setQuantity(int quantity) {
		Quantity = quantity;
	}

	public double getItemTotal() {
		return ItemTotal;
	}

	public void setItemTotal(double itemTotal) {
		ItemTotal = itemTotal;
	}


	@Override
	public String toString() {
		return "OrderItem [OrderItemId=" + OrderItemId + ", OrderId=" + OrderId + ", MenuId=" + MenuId + ", Quantity="
				+ Quantity + ", ItemTotal=" + ItemTotal + "]";
	}
	
	
	

}
