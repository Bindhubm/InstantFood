package com.tap.dao;

import java.util.List;

import com.tap.model.CartItem;

public interface CartItemDao {
	
	void addCartItem(CartItem ci);

	void updateCartItem(CartItem ci);

	void deleteCartItem(int id);

	CartItem getCartItem(int id);

	List<CartItem> getAllCartItem();
	
	CartItem getCartItemByMenuId(int cartId, int menuId);
	
	int getQuantityByMenuId(int cartId, int menuId);

}
