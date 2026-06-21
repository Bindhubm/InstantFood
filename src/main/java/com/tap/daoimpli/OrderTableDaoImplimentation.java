package com.tap.daoimpli;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderTableDao;
import com.tap.model.OrderTable;
import com.tap.utility.DBConnection;

public class OrderTableDaoImplimentation implements OrderTableDao{
	private static final String INSERT_QUERY =
			"INSERT INTO ordertable(UserId,RestaurantId,TotalAmount,Status,PaymentMode) VALUES(?,?,?,?,?)";

			private static final String SELECT_QUERY =
			"SELECT * FROM ordertable WHERE OrderId=?";

			private static final String SELECT_QUERY2 =
			"SELECT * FROM ordertable";

			private static final String UPDATE_QUERY =
			"UPDATE ordertable SET UserId=?, RestaurantId=?, TotalAmount=?, Status=?, PaymentMode=? WHERE OrderId=?";

			private static final String DELETE_QUERY =
			"DELETE FROM ordertable WHERE OrderId=?";

	@Override
	public void addOrder(OrderTable o) {
		Connection connection = DBConnection.getConnection();

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(INSERT_QUERY);

			pstmt.setInt(1, o.getUserId());
			pstmt.setInt(2, o.getRestaurantId());
			pstmt.setDouble(3, o.getTotalAmount());
			pstmt.setString(4, o.getStatus());
			pstmt.setString(5, o.getPaymentMode());

			int i = pstmt.executeUpdate();

			System.out.println(i);

		} catch (SQLException e) {

			e.printStackTrace();
		}		
	}

	@Override
	public void updateOrder(OrderTable o) {
		Connection connection =
				DBConnection.getConnection();

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(UPDATE_QUERY);

			pstmt.setInt(1, o.getUserId());
			pstmt.setInt(2, o.getRestaurantId());
			pstmt.setDouble(3, o.getTotalAmount());
			pstmt.setString(4, o.getStatus());
			pstmt.setString(5, o.getPaymentMode());
			pstmt.setInt(6, o.getOrderId());

			int i = pstmt.executeUpdate();

			System.out.println(i + " row updated");

		} catch (SQLException e) {

			e.printStackTrace();
		}		
	}

	@Override
	public void deleteOrder(int id) {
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
	public OrderTable getOrder(int id) {
		Connection connection = DBConnection.getConnection();

		OrderTable o = null;

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(SELECT_QUERY);

			pstmt.setInt(1, id);

			ResultSet res = pstmt.executeQuery();

			while(res.next()) {

				int orderId = res.getInt("OrderId");
				int userId = res.getInt("UserId");
				int restaurantId = res.getInt("RestaurantId");
				java.sql.Timestamp orderDate =
						res.getTimestamp("OrderDate");
				double totalAmount =
						res.getDouble("TotalAmount");
				String status =
						res.getString("Status");
				String paymentMode =
						res.getString("PaymentMode");

				o = new OrderTable(
						orderId,
						userId,
						restaurantId,
						orderDate,
						totalAmount,
						status,
						paymentMode);
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return o;
	}

	@Override
	public List<OrderTable> getAllOrder() {
		List<OrderTable> list =
				new ArrayList<OrderTable>();

		Connection connection =
				DBConnection.getConnection();

		try {

			Statement stmt =
					connection.createStatement();

			ResultSet res =
					stmt.executeQuery(SELECT_QUERY2);

			while(res.next()) {

				int orderId = res.getInt("OrderId");
				int userId = res.getInt("UserId");
				int restaurantId = res.getInt("RestaurantId");
				java.sql.Timestamp orderDate =
						res.getTimestamp("OrderDate");
				double totalAmount =
						res.getDouble("TotalAmount");
				String status =
						res.getString("Status");
				String paymentMode =
						res.getString("PaymentMode");

				OrderTable o = new OrderTable(
						orderId,
						userId,
						restaurantId,
						orderDate,
						totalAmount,
						status,
						paymentMode);

				list.add(o);
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return list;
	}

	@Override
	public List<OrderTable> getOrdersByUserId(int userId) {

	    List<OrderTable> orders =
	            new ArrayList<OrderTable>();

	    try {

	        Connection connection =
	                DBConnection.getConnection();

	        PreparedStatement pstmt =
	                connection.prepareStatement(
	                "SELECT * FROM ordertable WHERE UserId=? ORDER BY OrderId DESC");

	        pstmt.setInt(1, userId);

	        ResultSet rs =
	                pstmt.executeQuery();

	        while(rs.next()) {

	            OrderTable order =
	                    new OrderTable(
	                            rs.getInt("OrderId"),
	                            rs.getInt("UserId"),
	                            rs.getInt("RestaurantId"),
	                            rs.getTimestamp("OrderDate"),
	                            rs.getDouble("TotalAmount"),
	                            rs.getString("Status"),
	                            rs.getString("PaymentMode"));

	            orders.add(order);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return orders;
	}
	

}
