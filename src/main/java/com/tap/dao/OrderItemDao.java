package com.tap.dao;

import java.util.List;

import com.tap.model.OrderItem;

public interface OrderItemDao {
	
	void addOrderItem(OrderItem oi);

	void updateOrderItem(OrderItem oi);

	void deleteOrderItem(int id);

	OrderItem getOrderItem(int id);

	List<OrderItem> getAllOrderItem();

}
