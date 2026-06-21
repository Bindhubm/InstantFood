package com.tap.dao;

import java.util.List;

import com.tap.model.*;

public interface userDao {
	
	
	int addUser(User u);
	void updateUser(User u);
	void delete(User u );
	User getUser(int id);
	List<User> getAllUser();
	 User validateUser(String username, String password);

}
