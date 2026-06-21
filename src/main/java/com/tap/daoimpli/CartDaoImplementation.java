package com.tap.daoimpli;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.CartDao;
import com.tap.model.Cart;
import com.tap.utility.DBConnection;

public class CartDaoImplementation implements CartDao{
	
	
	private static final String INSERT_QUERY =
			"INSERT INTO cart(UserId) VALUES(?)";

			private static final String SELECT_QUERY =
			"SELECT * FROM cart WHERE CartId=?";

			private static final String SELECT_QUERY2 =
			"SELECT * FROM cart";

			private static final String UPDATE_QUERY =
			"UPDATE cart SET UserId=? WHERE CartId=?";

			private static final String DELETE_QUERY =
			"DELETE FROM cart WHERE CartId=?";
			
			@Override
			public void addCart(Cart c) {

				Connection connection = DBConnection.getConnection();

				try {

					PreparedStatement pstmt =
							connection.prepareStatement(INSERT_QUERY);

					pstmt.setInt(1, c.getUserId());

					int i = pstmt.executeUpdate();

					System.out.println(i);

				} catch (SQLException e) {

					e.printStackTrace();
				}
			}

			@Override
			public void updateCart(Cart c) {

				Connection connection = DBConnection.getConnection();

				try {

					PreparedStatement pstmt =
							connection.prepareStatement(UPDATE_QUERY);

					pstmt.setInt(1, c.getUserId());
					pstmt.setInt(2, c.getCartId());

					int i = pstmt.executeUpdate();

					System.out.println(i + " row updated");

				} catch (SQLException e) {

					e.printStackTrace();
				}
			}

	@Override
	public void deleteCart(int id) {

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
	public Cart getCart(int id) {

		Connection connection = DBConnection.getConnection();

		Cart c = null;

		try {

			PreparedStatement pstmt =
					connection.prepareStatement(SELECT_QUERY);

			pstmt.setInt(1, id);

			ResultSet res = pstmt.executeQuery();

			while(res.next()) {

				int cartId = res.getInt("CartId");
				int userId = res.getInt("UserId");

				c = new Cart(cartId, userId);
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return c;
	}

	@Override
	public List<Cart> getAllCart() {

		List<Cart> list = new ArrayList<Cart>();

		Connection connection = DBConnection.getConnection();

		try {

			Statement stmt = connection.createStatement();

			ResultSet res = stmt.executeQuery(SELECT_QUERY2);

			while(res.next()) {

				int cartId = res.getInt("CartId");
				int userId = res.getInt("UserId");

				Cart c = new Cart(cartId, userId);

				list.add(c);
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return list;
	}

}
