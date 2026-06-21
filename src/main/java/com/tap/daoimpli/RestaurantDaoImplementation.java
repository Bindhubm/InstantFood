package com.tap.daoimpli;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.RestaurantDao;
import com.tap.model.Restaurant;
import com.tap.utility.DBConnection;

public class RestaurantDaoImplementation  implements RestaurantDao {
	
	
	private static final String INSERT_QUERY =
			"INSERT INTO restaurant(RestaurantName,CuisineType,DeliveryTime,Address,Ratings,IsActive,Imagepath) VALUES(?,?,?,?,?,?,?)";

	private static final String SELECT_QUERY =
			"SELECT * FROM restaurant WHERE RestaurantId=?";

	private static final String SELECT_QUERY2 =
			"SELECT * FROM restaurant";

	private static final String UPDATE_QUERY =
			"UPDATE restaurant SET RestaurantName=?, CuisineType=?, DeliveryTime=?, Address=?, Ratings=?, IsActive=?, Imagepath=? WHERE RestaurantId=?";

	private static final String DELETE_QUERY =
			"DELETE FROM restaurant WHERE RestaurantId=?";

	@Override
	public void addRestaurant(Restaurant r) {
		Connection connection = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(INSERT_QUERY);
			pstmt.setString(1, r.getRestaurantName());
			pstmt.setString(2, r.getCuisineType());
			pstmt.setInt(3, r.getDeliveryTime());
			pstmt.setString(4, r.getAddress());
			pstmt.setDouble(5, r.getRatings());
			pstmt.setString(6, r.getIsActive());
			pstmt.setString(7, r.getImagePath());

			int i = pstmt.executeUpdate();

			System.out.println(i);			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}

	@Override
	public void updateRestaurant(Restaurant r) {
		Connection connection = DBConnection.getConnection();

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(UPDATE_QUERY);

			pstmt.setString(1, r.getRestaurantName());
			pstmt.setString(2, r.getCuisineType());
			pstmt.setInt(3, r.getDeliveryTime());
			pstmt.setString(4, r.getAddress());
			pstmt.setDouble(5, r.getRatings());
			pstmt.setString(6, r.getIsActive());
			pstmt.setString(7, r.getImagePath());
			pstmt.setInt(8, r.getRestaurantId());

			int i = pstmt.executeUpdate();

			System.out.println(i + " row updated");

		} catch (SQLException e) {

			e.printStackTrace();
		}		
	}

	@Override
	public void deleteRestaurant(int id) {
		Connection connection = DBConnection.getConnection();


		try {

			PreparedStatement pstmt =
					connection.prepareStatement(DELETE_QUERY);

			pstmt.setInt(1, id);

			int i = pstmt.executeUpdate();

			System.out.println("Rows affected = " + i);

		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

	@Override
	public Restaurant getRestaurant(int id) {
		
		Connection connection = DBConnection.getConnection();

		Restaurant r = null;

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(SELECT_QUERY);

			pstmt.setInt(1, id);

			ResultSet res = pstmt.executeQuery();

			while(res.next()) {

				int restaurantId = res.getInt("RestaurantId");
				String restaurantName = res.getString("RestaurantName");
				String cuisineType = res.getString("CuisineType");
				int deliveryTime = res.getInt("DeliveryTime");
				String address = res.getString("Address");
				double ratings = res.getDouble("Ratings");
				String isActive = res.getString("IsActive");
				String imagePath = res.getString("Imagepath");

				r = new Restaurant(
						restaurantId,
						restaurantName,
						cuisineType,
						deliveryTime,
						address,
						ratings,
						isActive,
						imagePath);
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return r;		
	}

	@Override
	public List<Restaurant> getAllRestaurant() {
		List<Restaurant> list = new ArrayList<Restaurant>();

		Connection connection = DBConnection.getConnection();

		try {

			Statement stmt = connection.createStatement();

			ResultSet res = stmt.executeQuery(SELECT_QUERY2);

			while(res.next()) {

				int restaurantId = res.getInt("RestaurantId");
				String restaurantName = res.getString("RestaurantName");
				String cuisineType = res.getString("CuisineType");
				int deliveryTime = res.getInt("DeliveryTime");
				String address = res.getString("Address");
				double ratings = res.getDouble("Ratings");
				String isActive = res.getString("IsActive");
				String imagePath = res.getString("Imagepath");

				Restaurant r = new Restaurant(
						restaurantId,
						restaurantName,
						cuisineType,
						deliveryTime,
						address,
						ratings,
						isActive,
						imagePath);

				list.add(r);
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return list;
		
	}
	@Override
	public List<Restaurant> searchRestaurants(
	        String keyword) {

	    List<Restaurant> restaurants =
	            new ArrayList<>();

	    try {

	        Connection connection =
	                DBConnection.getConnection();

	        PreparedStatement pstmt =
	                connection.prepareStatement(
	                "SELECT * FROM restaurant WHERE RestaurantName LIKE ?");

	        pstmt.setString(
	                1,
	                "%" + keyword + "%");

	        ResultSet rs =
	                pstmt.executeQuery();

	        while(rs.next()) {

	            Restaurant restaurant =
	                    new Restaurant(
	                            rs.getInt("RestaurantId"),
	                            rs.getString("RestaurantName"),
	                            rs.getString("CuisineType"),
	                            rs.getInt("DeliveryTime"),
	                            rs.getString("Address"),
	                            rs.getDouble("Ratings"),
	                            rs.getString("IsActive"),
	                            rs.getString("Imagepath"));

	            restaurants.add(restaurant);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return restaurants;
	}

	@Override
	public List<Restaurant> getRestaurantsByCuisine(
	        String cuisine) {

	    List<Restaurant> list =
	            new ArrayList<>();

	    Connection connection =
	            DBConnection.getConnection();

	    try {

	    	PreparedStatement pstmt =
	    	        connection.prepareStatement(
	    	        "SELECT * FROM restaurant WHERE CuisineType LIKE ?");

	    	pstmt.setString(
	    	        1,
	    	        "%" + cuisine + "%");
	        ResultSet res =
	                pstmt.executeQuery();

	        while(res.next()) {

	            Restaurant r =
	                    new Restaurant(
	                            res.getInt("RestaurantId"),
	                            res.getString("RestaurantName"),
	                            res.getString("CuisineType"),
	                            res.getInt("DeliveryTime"),
	                            res.getString("Address"),
	                            res.getDouble("Ratings"),
	                            res.getString("IsActive"),
	                            res.getString("Imagepath"));

	            list.add(r);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}

	
}

