package com.tap.daoimpli;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDao;
import com.tap.model.Menu;
import com.tap.utility.DBConnection;

public class MenuDaoImplementation implements MenuDao{
	
	private static final String INSERT_QUERY =
			"INSERT INTO menu(RestaurantId,ItemName,Description,Price,IsAvailable,Ratings,ImagePath) VALUES(?,?,?,?,?,?,?)";

			private static final String SELECT_QUERY =
			"SELECT * FROM menu WHERE MenuId=?";

			private static final String SELECT_QUERY2 =
			"SELECT * FROM menu";

			private static final String UPDATE_QUERY =
			"UPDATE menu SET RestaurantId=?, ItemName=?, Description=?, Price=?, IsAvailable=?, Ratings=?, ImagePath=? WHERE MenuId=?";

			private static final String DELETE_QUERY =
			"DELETE FROM menu WHERE MenuId=?";

	@Override
	public void addMenu(Menu m) {
		Connection connection = DBConnection.getConnection();

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(INSERT_QUERY);

			pstmt.setInt(1, m.getRestaurantId());
			pstmt.setString(2, m.getItemName());
			pstmt.setString(3, m.getDescription());
			pstmt.setDouble(4, m.getPrice());
			pstmt.setString(5, m.getIsAvailable());
			pstmt.setDouble(6, m.getRatings());
			pstmt.setString(7, m.getImagePath());

			int i = pstmt.executeUpdate();

			System.out.println(i);

		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}

	@Override
	public void updateMenu(Menu m) {
		Connection connection = DBConnection.getConnection();

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(UPDATE_QUERY);

			pstmt.setInt(1, m.getRestaurantId());
			pstmt.setString(2, m.getItemName());
			pstmt.setString(3, m.getDescription());
			pstmt.setDouble(4, m.getPrice());
			pstmt.setString(5, m.getIsAvailable());
			pstmt.setDouble(6, m.getRatings());
			pstmt.setString(7, m.getImagePath());
			pstmt.setInt(8, m.getMenuId());

			int i = pstmt.executeUpdate();

			System.out.println(i + " row updated");

		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}

	@Override
	public void deleteMenu(int id) {
		Connection connection = DBConnection.getConnection();

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(DELETE_QUERY);

			pstmt.setInt(1, id);

			int i = pstmt.executeUpdate();

			System.out.println(i + " row deleted");

		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}

	@Override
	public Menu getMenu(int id) {
		Connection connection = DBConnection.getConnection();

		Menu m = null;

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(SELECT_QUERY);

			pstmt.setInt(1, id);

			ResultSet res = pstmt.executeQuery();

			while(res.next()) {

				int menuId = res.getInt("MenuId");
				int restaurantId = res.getInt("RestaurantId");
				String itemName = res.getString("ItemName");
				String description = res.getString("Description");
				double price = res.getDouble("Price");
				String isAvailable = res.getString("IsAvailable");
				double ratings = res.getDouble("Ratings");
				String imagePath = res.getString("ImagePath");

				m = new Menu(
						menuId,
						restaurantId,
						itemName,
						description,
						price,
						isAvailable,
						ratings,
						imagePath);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return m;
	}

	@Override
	public List<Menu> getAllMenu() {
		List<Menu> list = new ArrayList<Menu>();

		Connection connection = DBConnection.getConnection();

		try {

			Statement stmt = connection.createStatement();

			ResultSet res = stmt.executeQuery(SELECT_QUERY2);

			while(res.next()) {

				int menuId = res.getInt("MenuId");
				int restaurantId = res.getInt("RestaurantId");
				String itemName = res.getString("ItemName");
				String description = res.getString("Description");
				double price = res.getDouble("Price");
				String isAvailable = res.getString("IsAvailable");
				double ratings = res.getDouble("Ratings");
				String imagePath = res.getString("ImagePath");

				Menu m = new Menu(
						menuId,
						restaurantId,
						itemName,
						description,
						price,
						isAvailable,
						ratings,
						imagePath);

				list.add(m);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<Menu> getMenuByRestaurantId(int restaurantId) {
		List<Menu> list = new ArrayList<Menu>();

	    Connection connection = DBConnection.getConnection();

	    try {

	        PreparedStatement pstmt =
	                connection.prepareStatement(
	                        "SELECT * FROM menu WHERE RestaurantId=?");

	        pstmt.setInt(1, restaurantId);

	        ResultSet res = pstmt.executeQuery();

	        while(res.next()) {

	            int menuId = res.getInt("MenuId");
	            String itemName = res.getString("ItemName");
	            String description = res.getString("Description");
	            double price = res.getDouble("Price");
	            String isAvailable = res.getString("IsAvailable");
	            double ratings = res.getDouble("Ratings");
	            String imagePath = res.getString("ImagePath");

	            Menu m = new Menu(
	                    menuId,
	                    restaurantId,
	                    itemName,
	                    description,
	                    price,
	                    isAvailable,
	                    ratings,
	                    imagePath);

	            list.add(m);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return list;
	
	}

	@Override
	public List<Menu> searchMenuItems(
	        int restaurantId,
	        String keyword) {

	    List<Menu> list =
	            new ArrayList<>();

	    Connection connection =
	            DBConnection.getConnection();

	    try {

	        PreparedStatement pstmt =
	                connection.prepareStatement(

	                "SELECT * FROM menu "
	              + "WHERE RestaurantId=? "
	              + "AND ItemName LIKE ?");

	        pstmt.setInt(1, restaurantId);

	        pstmt.setString(
	                2,
	                "%" + keyword + "%");

	        ResultSet res =
	                pstmt.executeQuery();

	        while(res.next()) {

	            Menu m = new Menu(
	                    res.getInt("MenuId"),
	                    res.getInt("RestaurantId"),
	                    res.getString("ItemName"),
	                    res.getString("Description"),
	                    res.getDouble("Price"),
	                    res.getString("IsAvailable"),
	                    res.getDouble("Ratings"),
	                    res.getString("ImagePath"));

	            list.add(m);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
	
	

}
