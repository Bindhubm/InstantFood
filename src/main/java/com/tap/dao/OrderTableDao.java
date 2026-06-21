package com.tap.dao;

import java.util.List;

import com.tap.model.OrderTable;

public interface OrderTableDao {
	
	void addOrder(OrderTable o);

	void updateOrder(OrderTable o);

	void deleteOrder(int id);

	OrderTable getOrder(int id);

	List<OrderTable> getAllOrder();
	
	List<OrderTable> getOrdersByUserId(int userId);
}


