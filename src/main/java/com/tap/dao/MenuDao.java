package com.tap.dao;

import java.util.List;

import com.tap.model.Menu;

public interface MenuDao {
	void addMenu(Menu m);

	void updateMenu(Menu m);

	void deleteMenu(int id);

	Menu getMenu(int id);

	List<Menu> getAllMenu();
	
	List<Menu> getMenuByRestaurantId(int restaurantId);
	
	List<Menu> searchMenuItems(
	        int restaurantId,
	        String keyword);

}
