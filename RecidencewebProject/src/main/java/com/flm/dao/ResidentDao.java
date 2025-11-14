package com.flm.dao;

import java.sql.Connection;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.flm.Utility.Constants;
import com.flm.Utility.DBConnections;

import com.flm.model.Resident;


public class ResidentDao {
	
	public void savecomplaint(Resident resident) {
		Connection connection;
		try {
			 connection = DBConnections.getConnection();
			
			PreparedStatement statement = connection.prepareStatement(Constants.Insert_residentcomplaint);
			 connection.setAutoCommit(true);
			 
			statement.setString(1, resident.getResidentname());
			statement.setInt(2, resident.getBulidingnumber());
			statement.setInt(3, resident.getAptnumber());
			statement.setString(4, resident.getUser_email());
			statement.setString(5, resident.getComplaint());
			statement.setString(6, resident.getComplaintStatus());
			statement.executeUpdate();
		
		} 
		
		catch (SQLException | ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public List<Resident> getAllComplaints() {
	    List<Resident> complaints = new ArrayList<>();

	    try { 
	    	Connection connection = DBConnections.getConnection();
	         PreparedStatement statement = connection.prepareStatement(Constants.GET_allresident);
	         
	        
	        ResultSet rs = statement.executeQuery();

	        while (rs.next()) {
	            Resident r = new Resident();
	          
                r.setComplaintId(rs.getInt("complaint_id"));
	            r.setResidentname(rs.getString("residentname"));
	            r.setBulidingnumber(rs.getInt("bulidingnumber"));
	            r.setAptnumber(rs.getInt("aptnumber"));
	            r.setComplaint(rs.getString("complaint"));
	            r.setComplaintStatus(rs.getString("complaintstatus"));
	            r.setUser_email(rs.getString("user_email"));
	            complaints.add(r);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return complaints;
	}
  
	
	
	
	public List<Resident> getComplaintsByEmail(String email) {
	    List<Resident> complaints = new ArrayList<>();

	    try { 
	    	Connection connection = DBConnections.getConnection();
	         PreparedStatement statement = connection.prepareStatement(Constants.GET_resident);
	         
	        statement.setString(1, email);
	        ResultSet rs = statement.executeQuery();

	        while (rs.next()) {
	            Resident r = new Resident();
	          
                r.setComplaintId(rs.getInt("complaint_id"));
	            r.setResidentname(rs.getString("residentname"));
	            r.setBulidingnumber(rs.getInt("bulidingnumber"));
	            r.setAptnumber(rs.getInt("aptnumber"));
	            r.setComplaint(rs.getString("complaint"));
	            r.setComplaintStatus(rs.getString("complaintstatus"));
	            r.setUser_email(email);
	            complaints.add(r);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return complaints;
	}

	
public void updateComplaint(Resident res) {
		
		try {
			Connection connection = DBConnections.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.Update_res);
			statement.setString(1,res.getComplaintStatus());
			statement.setInt(2, res.getComplaintId());
			statement.setString(3, res.getUser_email());

			//statement.setString(3,res.getComplaint() );
			
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}
	
	public void deleteComplaint(int complaint_id) {
		try {
			Connection connection = DBConnections.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.delete_Emp);
			statement.setInt(1,complaint_id);
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		
	}
		
	
}
