package com.flm.Servlet;

import java.io.IOException;

import com.flm.dao.ResidentDao;
import com.flm.model.Resident;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/addcomplaint")
public class AddComplaintServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String residentname = request.getParameter("residentname");
		int buildingnumber = Integer.parseInt(request.getParameter("bulidingnumber")); 
		int aptnumber      = Integer.parseInt(request.getParameter("aptnumber"));      
		String complaint =request.getParameter("complaint");
		String complaintstatus =request.getParameter("complaintstatus");
		String user_email=request.getParameter("user_email");
		Resident resident=new Resident(residentname,buildingnumber,aptnumber,user_email, complaint,complaintstatus);
		ResidentDao residentdao=new ResidentDao();
		residentdao.savecomplaint(resident);
	    RequestDispatcher requestDispatcher = request.getRequestDispatcher("Resident.jsp");
	    requestDispatcher.forward(request, response);
		
	}

}
