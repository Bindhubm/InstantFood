package com.tap.model;

public class Menu {
	
	private int MenuId;
	private int RestaurantId;
	private String ItemName;
	private String Description;
	private double Price;
	private String IsAvailable;
	private double Ratings;
	private String ImagePath;

	public Menu() {
	}

	public Menu(int restaurantId, String itemName,
			String description, double price,
			String isAvailable, double ratings,
			String imagePath) {

		RestaurantId = restaurantId;
		ItemName = itemName;
		Description = description;
		Price = price;
		IsAvailable = isAvailable;
		Ratings = ratings;
		ImagePath = imagePath;
	}
	

	public Menu(int menuId, int restaurantId, String itemName, String description, double price, String isAvailable,
			double ratings, String imagePath) {
		super();
		MenuId = menuId;
		RestaurantId = restaurantId;
		ItemName = itemName;
		Description = description;
		Price = price;
		IsAvailable = isAvailable;
		Ratings = ratings;
		ImagePath = imagePath;
	}

	public int getMenuId() {
		return MenuId;
	}

	public void setMenuId(int menuId) {
		MenuId = menuId;
	}

	public int getRestaurantId() {
		return RestaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		RestaurantId = restaurantId;
	}

	public String getItemName() {
		return ItemName;
	}

	public void setItemName(String itemName) {
		ItemName = itemName;
	}

	public String getDescription() {
		return Description;
	}

	public void setDescription(String description) {
		Description = description;
	}

	public double getPrice() {
		return Price;
	}

	public void setPrice(double price) {
		Price = price;
	}

	public String getIsAvailable() {
		return IsAvailable;
	}

	public void setIsAvailable(String isAvailable) {
		IsAvailable = isAvailable;
	}

	public double getRatings() {
		return Ratings;
	}

	public void setRatings(double ratings) {
		Ratings = ratings;
	}

	public String getImagePath() {
		return ImagePath;
	}

	public void setImagePath(String imagePath) {
		ImagePath = imagePath;
	}

	@Override
	public String toString() {
		return "Menu [MenuId=" + MenuId + ", RestaurantId=" + RestaurantId + ", ItemName=" + ItemName + ", Description="
				+ Description + ", Price=" + Price + ", IsAvailable=" + IsAvailable + ", Ratings=" + Ratings
				+ ", ImagePath=" + ImagePath + "]";
	}
  
	
	

}
