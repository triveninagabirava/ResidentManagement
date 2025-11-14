<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Resident Complaint Form</title>
<link rel="stylesheet" type="text/css" href="CSS/Style.css">
</head>
<body class="resident-page">
  <div class="overlay">
    <div class="form-container">
      <h1>Resident Complaint Form</h1>
      <p class="page-subtitle">Let us know what needs attention in your community.</p>

      <form action="addcomplaint" method="post">
        <label for="residentname">Resident Name:</label>
        <input type="text" id="residentname" name="residentname" placeholder="Enter your name">

        <label for="buildingnumber">Building Number:</label>
        <input type="text" id="buildingnumber" name="bulidingnumber" placeholder="Enter your building number">

        <label for="aptnumber">Apt Number:</label>
        <input type="text" id="aptnumber" name="aptnumber" placeholder="Enter your apartment number">

        <label for="user_email">User Email:</label>
        <input type="text" id="user_email" name="user_email" placeholder="Enter your email">

        <label for="complaint">Complaint:</label>
        <textarea id="complaint" rows="3" cols="40" name="complaint" placeholder="Describe your complaint"></textarea>

        <label for="complaintstatus">Complaint Status:</label>
        <select id="complaintstatus" name="complaintstatus">
          <option value="Raised">Raised</option>
          <option value="In Progress">In Progress</option>
          <option value="Solved">Solved</option>
        </select>

        <input type="submit" value="Submit Complaint">
      </form>

      <div class="footer-note">© 2025 Resident Portal</div>
    </div>
  </div>
</body>
</html>

