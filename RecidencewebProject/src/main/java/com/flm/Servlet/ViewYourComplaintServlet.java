package com.flm.Servlet;

import java.io.IOException;

import java.util.List;

import com.flm.dao.ResidentDao;
import com.flm.model.Resident;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/viewyourcomplaint")
public class ViewYourComplaintServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("email");  // logged-in user
    
        ResidentDao dao = new ResidentDao();
        List<Resident> complaints = dao.getComplaintsByEmail(email);
       request.setAttribute("complaints", complaints);
       
      // System.out.println("POJO bulidingnumber = " + r.getBulidingnumber());

        RequestDispatcher rd = request.getRequestDispatcher("ViewYourComplaint.jsp");
        rd.forward(request, response);
    }
}

