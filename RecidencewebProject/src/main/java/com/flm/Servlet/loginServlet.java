package com.flm.Servlet;

import jakarta.servlet.RequestDispatcher;



import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import com.flm.dao.*;
import com.flm.dao.UserDao;
import com.flm.model.Users;

@WebServlet("/loginServlet")
public class loginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
			String email = request.getParameter("email");
			String password = request.getParameter("password");
			String role = request.getParameter("role");
			 Users user=new Users(email,password,role);   
			 UserDao userdao=new UserDao();
			 boolean isValid=userdao.validateUser(user);
			 
			 
			 if(isValid) {
				 if(role.equalsIgnoreCase("Admin")) {
					 HttpSession session = request.getSession();
						 session.setAttribute("email", email);
				 
				 RequestDispatcher requestDispatcher = request.getRequestDispatcher("/Admin.jsp");
				 requestDispatcher.forward(request, response); 
				 }
				 else if(role.equalsIgnoreCase("resident")){
					 HttpSession session = request.getSession();
						 session.setAttribute("email", email);
					
						 RequestDispatcher requestDispatcher = request.getRequestDispatcher("/Resident.jsp");
						 requestDispatcher.forward(request, response); 
				 }
				 
			 }
			 else {
			 RequestDispatcher requestDispatcher = request.getRequestDispatcher("/Invaliduser.jsp");
			 requestDispatcher.forward(request, response);
			 }
				
		}

}
