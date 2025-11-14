<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Resident Dashboard</title>
<link rel="stylesheet" type="text/css" href="CSS/Style.css">
</head>
<body class="resident-page">
  <div class="overlay overlay-dashboard">
    <div class="card card-wide">
      <div class="dashboard-header">
        <h1 class="page-title">Resident Dashboard</h1>
        <p class="page-subtitle">
          Welcome, <%= (session.getAttribute("email") != null ? session.getAttribute("email") : "Resident") %>
        </p>
      </div>

      <div class="dashboard-actions">
        <a href="AddComplaint.jsp" class="tile tile-add">
          <span class="tile-title">Add New Complaint</span>
          <span class="tile-desc">Raise a new maintenance or community issue.</span>
        </a>

        <a href="viewyourcomplaint" class="tile tile-view">
          <span class="tile-title">View Your Complaints</span>
          <span class="tile-desc">Track current status and history of your requests.</span>
        </a>

        <!-- If you still want these extra options, keep them as neutral tiles -->
        <a href="UpdatedeleteComplaint.jsp" class="tile">
          <span class="tile-title">Update / Delete Complaint</span>
          <span class="tile-desc">Quickly edit or remove your existing complaints.</span>
        </a>

        <a href="VeiwHistroy.jsp" class="tile">
          <span class="tile-title">View History</span>
          <span class="tile-desc">See all your closed and past complaints.</span>
        </a>

       
        <a href="<%= request.getContextPath() %>/logout" class="tile tile-logout">
  <span class="tile-title">Logout</span>
  <span class="tile-desc">Securely sign out of MacarthurPark.</span>
</a>

      </div>

      <div class="footer-note">MacarthurPark © 2025</div>
    </div>
  </div>
</body>
</html>
