package com.flm.Servlet;

import jakarta.servlet.RequestDispatcher;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.flm.dao.UserDao;
import com.flm.dao.UserDao;
import com.flm.model.Users;
import com.flm.model.Users;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("email");
		String password = request.getParameter("password");
	    String confirmpassword = request.getParameter("confirmpassword");
		String role =request.getParameter("role");
		Users user=new Users(email,password,role);
		UserDao userdao=new UserDao();
		userdao.saveUser(user);
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("Index.html");
		requestDispatcher.forward(request, response);
		
		
	}

	
}
