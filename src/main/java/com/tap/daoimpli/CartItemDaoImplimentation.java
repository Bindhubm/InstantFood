package com.tap.daoimpli;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.CartItemDao;
import com.tap.model.CartItem;
import com.tap.utility.DBConnection;

public class CartItemDaoImplimentation implements CartItemDao {


	private static final String INSERT_QUERY =
			"INSERT INTO cartitem(CartId,MenuId,Quantity,TotalPrice) VALUES(?,?,?,?)";

	private static final String SELECT_QUERY =
			"SELECT * FROM cartitem WHERE CartItemId=?";

	private static final String SELECT_QUERY2 =
			"SELECT * FROM cartitem";

	private static final String UPDATE_QUERY =
			"UPDATE cartitem SET CartId=?, MenuId=?, Quantity=?, TotalPrice=? WHERE CartItemId=?";

	private static final String DELETE_QUERY =
			"DELETE FROM cartitem WHERE CartItemId=?";

	@Override
	public void addCartItem(CartItem ci) {

		Connection connection = DBConnection.getConnection();

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(INSERT_QUERY);

			pstmt.setInt(1, ci.getCartId());
			pstmt.setInt(2, ci.getMenuId());
			pstmt.setInt(3, ci.getQuantity());
			pstmt.setDouble(4, ci.getTotalPrice());

			int i = pstmt.executeUpdate();

			System.out.println(i);

		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

	@Override
	public void updateCartItem(CartItem ci) {

		Connection connection = DBConnection.getConnection();

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(UPDATE_QUERY);

			pstmt.setInt(1, ci.getCartId());
			pstmt.setInt(2, ci.getMenuId());
			pstmt.setInt(3, ci.getQuantity());
			pstmt.setDouble(4, ci.getTotalPrice());
			pstmt.setInt(5, ci.getCartItemId());

			int i = pstmt.executeUpdate();

			System.out.println(i + " row updated");

		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

	@Override
	public void deleteCartItem(int id) {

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
	public CartItem getCartItem(int id) {

		CartItem ci = null;

		Connection connection = DBConnection.getConnection();

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(SELECT_QUERY);

			pstmt.setInt(1, id);

			ResultSet res = pstmt.executeQuery();

			while(res.next()) {

				int cartItemId = res.getInt("CartItemId");
				int cartId = res.getInt("CartId");
				int menuId = res.getInt("MenuId");
				int quantity = res.getInt("Quantity");
				double totalPrice = res.getDouble("TotalPrice");

				ci = new CartItem(
						cartItemId,
						cartId,
						menuId,
						quantity,
						totalPrice);
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return ci;
	}

	@Override
	public List<CartItem> getAllCartItem() {

		List<CartItem> list = new ArrayList<CartItem>();

		Connection connection = DBConnection.getConnection();

		try {

			Statement stmt = connection.createStatement();

			ResultSet res = stmt.executeQuery(SELECT_QUERY2);

			while(res.next()) {

				int cartItemId = res.getInt("CartItemId");
				int cartId = res.getInt("CartId");
				int menuId = res.getInt("MenuId");
				int quantity = res.getInt("Quantity");
				double totalPrice = res.getDouble("TotalPrice");

				CartItem ci = new CartItem(
						cartItemId,
						cartId,
						menuId,
						quantity,
						totalPrice);

				list.add(ci);
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return list;
	}

	@Override
	public CartItem getCartItemByMenuId(int cartId, int menuId) {

		CartItem item = null;

		Connection connection =
				DBConnection.getConnection();

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(
							"SELECT * FROM cartitem WHERE CartId=? AND MenuId=?");

			pstmt.setInt(1, cartId);
			pstmt.setInt(2, menuId);

			ResultSet res =
					pstmt.executeQuery();

			if(res.next()) {

				item = new CartItem(
						res.getInt("CartItemId"),
						res.getInt("CartId"),
						res.getInt("MenuId"),
						res.getInt("Quantity"),
						res.getDouble("TotalPrice"));
			}

		} catch(Exception e) {
			e.printStackTrace();
		}

		return item;
	}

	@Override
	public int getQuantityByMenuId(int cartId, int menuId) {

		int quantity = 0;

		try {

			Connection connection =
					DBConnection.getConnection();

			PreparedStatement pstmt =
					connection.prepareStatement(
							"SELECT Quantity FROM cartitem WHERE CartId=? AND MenuId=?");

			pstmt.setInt(1, cartId);
			pstmt.setInt(2, menuId);

			ResultSet rs =
					pstmt.executeQuery();

			if(rs.next()) {

				quantity =
						rs.getInt("Quantity");
			}

		} catch(Exception e) {

			e.printStackTrace();
		}

		return quantity;
	}


}
