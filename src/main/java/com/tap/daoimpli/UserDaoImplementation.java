package com.tap.daoimpli;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.userDao;
import com.tap.model.User;
import com.tap.utility.DBConnection;

public class UserDaoImplementation implements userDao{
	
	private static final String INSERT_QUERY =
			"INSERT INTO user(UserName, Password, Email, Adress, Role, LastLoginDate) VALUES (?, ?, ?, ?, ?, ?)";
	private static final String SELECT_QUERY = "SELECT * FROM user WHERE UserId = ?";
	private static final String SELECT_QUERY2 =  "SELECT * FROM user";
	private static final String UPDATE_QUERY =  "UPDATE USER "
			+ "SET UserName=?, Password=?, "
			+ "Email=?, adress=?, LastLogindate=?"
			+ "WHERE UserId =?";
	private static final String DELETE_QUERY = "DELETE FROM user WHERE UserId=?";
	




	@Override
	public int addUser(User u) {
		Connection connection=DBConnection.getConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(INSERT_QUERY);
			
			pstmt.setString(1, u.getUserName());
			pstmt.setString(2, u.getPassword());
			pstmt.setString(3, u.getEmail());
			pstmt.setString(4,u.getAdress());
			pstmt.setString(5, u.getRole());
			pstmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
			
			int i = pstmt.executeUpdate();
			return i;


		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0;
		 
	}

	@Override
	public void updateUser(User u) {
		Connection connection=DBConnection.getConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(UPDATE_QUERY);
			pstmt.setString(1, u.getUserName());
			pstmt.setString(2, u.getPassword());
			pstmt.setString(3, u.getEmail());
			pstmt.setString(4,u.getAdress());
			pstmt.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
			pstmt.setInt(6, u.getUserId());
			int i = pstmt.executeUpdate();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void delete(User u) {

		Connection connection = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(DELETE_QUERY);
			pstmt.setInt(1, u.getUserId());

			int i = pstmt.executeUpdate();

			System.out.println(i + " row deleted");
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public User getUser(int id) {
		Connection connection=DBConnection.getConnection();
		User u = null;
		try {
			PreparedStatement pstmt = connection.prepareStatement(SELECT_QUERY);
			
			pstmt.setInt(1,id);
			
			ResultSet res = pstmt.executeQuery();
			
			
			while(res.next()) {
				u = getUserByResultSet( res);

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return u;
		
	}

	@Override
	public List<User> getAllUser() {
		
		List <User> list = new ArrayList<User>();
		Connection connection=DBConnection.getConnection();
		try {
			Statement stmt = connection.createStatement();
			ResultSet res = stmt.executeQuery(SELECT_QUERY2);
			
			while(res.next()) {
				User u = getUserByResultSet(res);
				list.add(u);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
		

		
	}
	
	@Override
	public User validateUser(String username, String password) {

	    User user = null;

	    try {

	        Connection connection =
	                DBConnection.getConnection();

	        PreparedStatement pstmt =
	                connection.prepareStatement(
	                "SELECT * FROM user WHERE UserName=? AND Password=?");

	        pstmt.setString(1, username);
	        pstmt.setString(2, password);

	        ResultSet rs =
	                pstmt.executeQuery();

	        if(rs.next()) {

	            user =
	                    getUserByResultSet(rs);
	        }

	    } catch(Exception e) {

	        e.printStackTrace();
	    }

	    return user;
	}
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	}
	
	
	
	private static User getUserByResultSet(ResultSet res) throws SQLException{

		int userId = res.getInt("UserId");
		String userName = res.getString("UserName");
		String Password =  res.getString("Password");
		String Email =  res.getString("Email");
		String Adress =  res.getString("Adress");
		String Role =  res.getString("Role");
		Timestamp CreatedDate =  res.getTimestamp("CreatedDate");
		Timestamp LastLoginDate =  res.getTimestamp("LastLoginDate");
		
		User u = new User(userId, userName, Password, Email, Adress, Role, CreatedDate, LastLoginDate);
        return u;

		
	}

}








