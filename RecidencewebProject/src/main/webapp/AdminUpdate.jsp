<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.flm.model.Resident" %>
<%@ page import="com.flm.dao.ResidentDao" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Complaint</title>
<link rel="stylesheet" type="text/css" href="CSS/Style.css">
</head>
<body class="resident-page">
  <div class="overlay">
    <div class="form-container">
      <h1>Update Complaint Status</h1>
      <p class="page-subtitle">Change the current status of your complaint.</p>

      <%
        String email = request.getParameter("user_email");
        String complaintId = request.getParameter("complaint_id");
      %>

      <form action="<%= request.getContextPath() %>/adminupdateservlet" method="post">
        <input type="hidden" name="user_email" value="<%= email %>">
        <input type="hidden" name="complaint_id" value="<%= complaintId %>">

        <label for="complaintstatus">Complaint Status:</label>
        <select name="complaintstatus" id="complaintstatus">
          <option value="Raised">Raised</option>
          <option value="In Progress">In Progress</option>
          <option value="Solved">Solved</option>
        </select>

        <input type="submit" value="Update">
      </form>
    </div>
  </div>
</body>
</html>