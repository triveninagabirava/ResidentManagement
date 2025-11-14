<%@ page import="java.util.*, com.flm.model.*"
    language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.net.URLEncoder" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Resident Complaints</title>
<link rel="stylesheet" type="text/css" href="CSS/Style.css">
</head>
<body class="resident-page">
  <div class="overlay overlay-dashboard">
    <h2 class="page-title">Your Complaints</h2>
    <p class="page-subtitle">Review and manage the complaints you’ve submitted.</p>

    <div class="table-wrap">
      <%
        List<Resident> complaints = (List<Resident>) request.getAttribute("complaints");
      %>

      <table>
        <tr>
          <th>Complaint ID</th>
          <th>Resident Name</th>
          <th>Building Number</th>
          <th>Apt Number</th>
          <th>UserEmail</th>
          <th>Complaint</th>
          <th>Status</th>
          <th>Update</th>
          <th>Delete</th>
        </tr>
        <%
          if (complaints != null) {
            for (Resident r : complaints) {
        %>
        <tr>
          <td><%= r.getComplaintId() %></td>
          <td><%= r.getResidentname() %></td>
          <td><%= r.getBulidingnumber() %></td>
          <td><%= r.getAptnumber() %></td>
          <td><%= r.getUser_email() %></td>
          <td><%= r.getComplaint() %></td>
          <td><%= r.getComplaintStatus() %></td>

          <td>
            <a class="table-action update"
               href="<%= request.getContextPath() %>/AdminUpdate.jsp?complaint_id=<%= r.getComplaintId() %>&user_email=<%= r.getUser_email() %>">
              Update
            </a>
          </td>
          <td>
            <a class="table-action delete"
               href="<%= request.getContextPath() %>/admindeleteservlet?complaint_id=<%= r.getComplaintId() %>">
              Delete
            </a>
          </td>
        </tr>
        <%
            }
          }
        %>
      </table>
    </div>
  </div>
</body>
</html>