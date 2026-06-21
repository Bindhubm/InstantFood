package com.tap.daoimpli;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderItemDao;
import com.tap.model.OrderItem;
import com.tap.utility.DBConnection;

public class OrderItemDaoImplementation implements OrderItemDao{



	private static final String INSERT_QUERY =
			"INSERT INTO orderitem(OrderId,MenuId,Quantity,ItemTotal) VALUES(?,?,?,?)";

	private static final String SELECT_QUERY =
			"SELECT * FROM orderitem WHERE OrderItemId=?";

	private static final String SELECT_QUERY2 =
			"SELECT * FROM orderitem";

	private static final String UPDATE_QUERY =
			"UPDATE orderitem SET OrderId=?, MenuId=?, Quantity=?, ItemTotal=? WHERE OrderItemId=?";

	private static final String DELETE_QUERY =
			"DELETE FROM orderitem WHERE OrderItemId=?";

	@Override
	public void addOrderItem(OrderItem oi) {
		Connection connection = DBConnection.getConnection();

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(INSERT_QUERY);

			pstmt.setInt(1, oi.getOrderId());
			pstmt.setInt(2, oi.getMenuId());
			pstmt.setInt(3, oi.getQuantity());
			pstmt.setDouble(4, oi.getItemTotal());

			int i = pstmt.executeUpdate();

			System.out.println(i);

		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

	@Override
	public void updateOrderItem(OrderItem oi) {

		Connection connection =
				DBConnection.getConnection();

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(UPDATE_QUERY);

			pstmt.setInt(1, oi.getOrderId());
			pstmt.setInt(2, oi.getMenuId());
			pstmt.setInt(3, oi.getQuantity());
			pstmt.setDouble(4, oi.getItemTotal());
			pstmt.setInt(5, oi.getOrderItemId());

			int i = pstmt.executeUpdate();

			System.out.println(i + " row updated");

		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

	@Override
	public void deleteOrderItem(int id) {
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
	public OrderItem getOrderItem(int id) {

		Connection connection = DBConnection.getConnection();

		OrderItem oi = null;

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(SELECT_QUERY);

			pstmt.setInt(1, id);

			ResultSet res = pstmt.executeQuery();

			while(res.next()) {

				int orderItemId = res.getInt("OrderItemId");
				int orderId = res.getInt("OrderId");
				int menuId = res.getInt("MenuId");
				int quantity = res.getInt("Quantity");
				double itemTotal = res.getDouble("ItemTotal");

				oi = new OrderItem(
						orderItemId,
						orderId,
						menuId,
						quantity,
						itemTotal);
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return oi;
	}
	

	@Override
	public List<OrderItem> getAllOrderItem() {

		List<OrderItem> list =
				new ArrayList<OrderItem>();

		Connection connection =
				DBConnection.getConnection();

		try {

			Statement stmt =
					connection.createStatement();

			ResultSet res =
					stmt.executeQuery(SELECT_QUERY2);

			while(res.next()) {

				int orderItemId = res.getInt("OrderItemId");
				int orderId = res.getInt("OrderId");
				int menuId = res.getInt("MenuId");
				int quantity = res.getInt("Quantity");
				double itemTotal = res.getDouble("ItemTotal");

				OrderItem oi = new OrderItem(
						orderItemId,
						orderId,
						menuId,
						quantity,
						itemTotal);

				list.add(oi);
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return list;
	}


}
