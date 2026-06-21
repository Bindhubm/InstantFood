package com.tap.model;

public class Restaurant {
	
	
	
		private int RestaurantId;
		private String RestaurantName;
		private String CuisineType;
		private int DeliveryTime;
		private String Address;
		private double Ratings;
		private String IsActive;
		private String ImagePath;

		public Restaurant() {

		}

		public Restaurant(int restaurantId, String restaurantName,
				String cuisineType, int deliveryTime,
				String address, double ratings,
				String isActive, String imagePath) {

			RestaurantId = restaurantId;
			RestaurantName = restaurantName;
			CuisineType = cuisineType;
			DeliveryTime = deliveryTime;
			Address = address;
			Ratings = ratings;
			IsActive = isActive;
			ImagePath = imagePath;
		}

		public Restaurant(String restaurantName,
				String cuisineType, int deliveryTime,
				String address, double ratings,
				String isActive, String imagePath) {

			RestaurantName = restaurantName;
			CuisineType = cuisineType;
			DeliveryTime = deliveryTime;
			Address = address;
			Ratings = ratings;
			IsActive = isActive;
			ImagePath = imagePath;
		}

		// Generate Getters and Setters

		@Override
		public String toString() {
			return "Restaurant [RestaurantId=" + RestaurantId
					+ ", RestaurantName=" + RestaurantName
					+ ", CuisineType=" + CuisineType
					+ ", DeliveryTime=" + DeliveryTime
					+ ", Address=" + Address
					+ ", Ratings=" + Ratings
					+ ", IsActive=" + IsActive
					+ ", ImagePath=" + ImagePath + "]";
			
			
			
		}

		public int getRestaurantId() {
			return RestaurantId;
		}

		public void setRestaurantId(int restaurantId) {
			RestaurantId = restaurantId;
		}

		public String getRestaurantName() {
			return RestaurantName;
		}

		public void setRestaurantName(String restaurantName) {
			RestaurantName = restaurantName;
		}

		public String getCuisineType() {
			return CuisineType;
		}

		public void setCuisineType(String cuisineType) {
			CuisineType = cuisineType;
		}

		public int getDeliveryTime() {
			return DeliveryTime;
		}

		public void setDeliveryTime(int deliveryTime) {
			DeliveryTime = deliveryTime;
		}

		public String getAddress() {
			return Address;
		}

		public void setAddress(String address) {
			Address = address;
		}

		public double getRatings() {
			return Ratings;
		}

		public void setRatings(double ratings) {
			Ratings = ratings;
		}

		public String getIsActive() {
			return IsActive;
		}

		public void setIsActive(String isActive) {
			IsActive = isActive;
		}

		public String getImagePath() {
			return ImagePath;
		}

		public void setImagePath(String imagePath) {
			ImagePath = imagePath;
		}
	}


