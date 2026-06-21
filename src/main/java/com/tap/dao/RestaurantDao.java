package com.tap.dao;

import java.util.List;

import com.tap.model.Restaurant;

public interface RestaurantDao {
	
	

		void addRestaurant(Restaurant r);

		void updateRestaurant(Restaurant r);

		void deleteRestaurant(int id);

		Restaurant getRestaurant(int id);

		List<Restaurant> getAllRestaurant();
		
		List<Restaurant> searchRestaurants(String keyword);
		
		List<Restaurant> getRestaurantsByCuisine(
		        String cuisine);
	}
	


