package com.flm.Servlet;
import java.io.IOException;
import com.flm.dao.ResidentDao;
import com.flm.model.Resident;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/update")
public class UpdateDeleteServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//String complaint = request.getParameter("complaint");
		String complaintstatus = request.getParameter("complaintstatus");
		int complaintId = Integer.parseInt(request.getParameter("complaint_id"));
		String userEmail = request.getParameter("user_email");

		// create and populate object
		Resident res = new Resident();
		//res.setComplaint(complaint);
		res.setComplaintStatus(complaintstatus);
		res.setComplaintId(complaintId);
		res.setUser_email(userEmail);  
		ResidentDao dao = new ResidentDao();
        dao.updateComplaint(res);   // <-- ACTUALLY DO THE UPDATE
		response.sendRedirect("viewyourcomplaint");

		
	}


}
