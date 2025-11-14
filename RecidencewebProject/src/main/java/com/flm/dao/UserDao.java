package com.flm.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.flm.Utility.Constants;
import com.flm.Utility.DBConnections;
import com.flm.Utility.DBConnections;
import com.flm.model.Users;
import com.flm.model.Users;

public class UserDao {
	
	public void saveUser(Users user) {
		Connection connection;
		try {
			 connection = DBConnections.getConnection();
			
			PreparedStatement statement = connection.prepareStatement(Constants.Insert_User);
			 connection.setAutoCommit(true);
			statement.setString(1, user.getEmail());
			statement.setString(2, user.getPassword());
			statement.setString(3, user.getRole());
			statement.executeUpdate();
		
		} 
		
		catch (SQLException | ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}


	
	public boolean validateUser(Users user) {
		try {
			Connection connection = DBConnections.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.GET_USER);
			statement.setString(1, user.getEmail());
			
			ResultSet resultSet = statement.executeQuery();
			String email=null;
			String password=null;
			String role=null;
			while(resultSet.next()) {
				email=resultSet.getString(1);
				password=resultSet.getString(2);
				role=resultSet.getString("role");
			}
			return (user.getEmail().trim().equalsIgnoreCase(email.trim()) 
				     && user.getPassword().trim().equalsIgnoreCase(password.trim()) 
				     && user.getRole().trim().equalsIgnoreCase(role.trim()));
 
			
			
		} 
		catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}


}
