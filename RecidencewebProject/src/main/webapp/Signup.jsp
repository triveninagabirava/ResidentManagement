<%@ page language="java" contentType="text/html; charset=UTF-8" 
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>MacarthurPark - Sign Up</title>
<link rel="stylesheet" type="text/css" href="CSS/Style.css">
</head>
<body class="login-page">
  <div class="overlay">
    <div class="card auth-card">
      <h1>Welcome to MacarthurPark</h1>
      <p class="page-subtitle">Create your resident account to access the community portal</p>

      <form action="RegisterServlet" method="post">
        <h2 class="page-title">Sign Up</h2>

        <label>Email:</label>
        <input type="email" name="email" placeholder="Enter email" required>

        <label>Password:</label>
        <input type="password" name="password" placeholder="Enter password" required>

        <label>Confirm Password:</label>
        <input type="password" name="confirmpassword" placeholder="Confirm your password" required>

        <label>Role:</label>
        <div class="roles">
          <label><input type="radio" name="role" value="Admin"> Admin</label>
          <label><input type="radio" name="role" value="Resident"> Resident</label>
        </div>

        <input type="submit" value="Sign Up">

        <p class="signup-text">
          Already have an account? <a href="Index.html">Login</a>
        </p>
      </form>
    </div>
  </div>
</body>
</html>


