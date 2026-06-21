package com.tap.model;

public class Cart {
	
	private int CartId;
	private int UserId;
	
	public Cart() {
		
	}

	public Cart(int cartId, int userId) {
		super();
		CartId = cartId;
		UserId = userId;
	}

	public Cart(int userId) {
		super();
		UserId = userId;
	}

	public int getCartId() {
		return CartId;
	}

	public void setCartId(int cartId) {
		CartId = cartId;
	}

	public int getUserId() {
		return UserId;
	}

	public void setUserId(int userId) {
		UserId = userId;
	}

	@Override
	public String toString() {
		return "Cart [CartId=" + CartId + ", UserId=" + UserId + "]";
	}
	
	

}
