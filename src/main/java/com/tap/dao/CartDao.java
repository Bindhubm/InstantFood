package com.tap.dao;

import java.util.List;

import com.tap.model.Cart;

public interface CartDao {
	
	void addCart(Cart c);

	void updateCart(Cart c);

	void deleteCart(int id);

	Cart getCart(int id);

	List<Cart> getAllCart();

}
