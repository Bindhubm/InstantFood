package com.tap.model;

public class CartItem {
	
	private int CartItemId;
	private int CartId;
	private int MenuId;
	private int Quantity;
	private double TotalPrice;
	
	public CartItem() {
		
	}

	public CartItem(int cartItemId, int cartId, int menuId, int quantity, double totalPrice) {
		super();
		CartItemId = cartItemId;
		CartId = cartId;
		MenuId = menuId;
		Quantity = quantity;
		TotalPrice = totalPrice;
	}

	public CartItem(int cartId, int menuId, int quantity, double totalPrice) {
		super();
		CartId = cartId;
		MenuId = menuId;
		Quantity = quantity;
		TotalPrice = totalPrice;
	}

	public int getCartItemId() {
		return CartItemId;
	}

	public void setCartItemId(int cartItemId) {
		CartItemId = cartItemId;
	}

	public int getCartId() {
		return CartId;
	}

	public void setCartId(int cartId) {
		CartId = cartId;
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

	public double getTotalPrice() {
		return TotalPrice;
	}

	public void setTotalPrice(double totalPrice) {
		TotalPrice = totalPrice;
	}

	@Override
	public String toString() {
		return "CartItem [CartItemId=" + CartItemId + ", CartId=" + CartId + ", MenuId=" + MenuId + ", Quantity="
				+ Quantity + ", TotalPrice=" + TotalPrice + "]";
	}
	

}
