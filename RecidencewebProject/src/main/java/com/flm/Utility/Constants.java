package com.flm.Utility;

public class Constants {
	public static final String url="jdbc:mysql://localhost:3306/gatedcommunity";
	public static final String username="root";
	public static final String password="1234";
	public static final String Insert_User="INSERT INTO users(email, password, Role) VALUES (?, ?, ?) ";
	public static final String get_details= "SELECT * FROM users WHERE email = ? AND password = ?";
	public static final String GET_USER="SELECT * FROM users WHERE email=?";
	public static final String Insert_residentcomplaint="Insert into resident(residentname, bulidingnumber,aptnumber,user_email,complaint,complaintstatus) values(?,?,?,?,?,?)";
	public static final String GET_resident="SELECT complaint_id, residentname, bulidingnumber, aptnumber, complaint, complaintstatus FROM resident WHERE LOWER(TRIM(user_email)) = LOWER(TRIM(?))";
	public static final String Update_res="UPDATE resident SET complaintstatus = ? WHERE complaint_id = ? AND user_email = ?";
	public static final String delete_Emp ="DELETE FROM resident WHERE complaint_id = ?";
	public static final String GET_allresident="SELECT * FROM resident";
}
