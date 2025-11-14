<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
<link rel="stylesheet" type="text/css" href="CSS/Style.css">
</head>

<body class="resident-page">  <!-- using same background/theme -->
  <div class="overlay overlay-dashboard">
    <div class="card card-wide">

      <div class="dashboard-header">
        <h1 class="page-title">Admin Dashboard</h1>
        <p class="page-subtitle">
          Welcome, 
          <%= (session.getAttribute("email") != null ? session.getAttribute("email") : "Admin") %>
        </p>
      </div>

      <div class="dashboard-actions">

        <a href="<%= request.getContextPath() %>/adminviewallcomplaint" class="tile tile-view">
          <span class="tile-title">View All Complaints</span>
          <span class="tile-desc">See all complaints from every resident.</span>
        </a>

        <a href="<%= request.getContextPath() %>/logout" class="tile tile-logout">
          <span class="tile-title">Logout</span>
          <span class="tile-desc">Securely sign out of MacArthurPark.</span>
        </a>

      </div>

      <div class="footer-note">MacArthurPark © 2025</div>
    </div>
  </div>
</body>
</html>
