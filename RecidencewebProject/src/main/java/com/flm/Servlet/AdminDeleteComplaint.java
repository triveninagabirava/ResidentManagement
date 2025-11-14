package com.flm.Servlet;

import java.io.IOException;

import com.flm.dao.ResidentDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/admindeleteservlet")
public class AdminDeleteComplaint extends HttpServlet{
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int compId = Integer.parseInt(request.getParameter("complaint_id"));
		ResidentDao commpdao = new  ResidentDao();
		commpdao.deleteComplaint(compId);
		//RequestDispatcher requestDispatcher = request.getRequestDispatcher("employees");// after delete redirecting to the employeeServlet
		//requestDispatcher.forward(request, response);
		
		response.sendRedirect("adminviewallcomplaint");
		
	}
}
