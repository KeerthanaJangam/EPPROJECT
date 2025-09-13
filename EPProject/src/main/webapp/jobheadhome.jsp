<%@page import="com.klef.ep.models.JobHead"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
JobHead jobhead=(JobHead) session.getAttribute("jobhead");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="ISO-8859-1">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>JobHead Home</title>
    <link rel="stylesheet" href="resources/css/jobheadhome.css">
    <script src="https://kit.fontawesome.com/a076d05399.js" crossorigin="anonymous"></script>
    <style>
        /* Additional CSS for full background image */
        html, body 
        {
            height: 100%;
            margin: 0;
            padding: 0;
        }
        body 
        {
            background-image: url('resources/images/recruiter.jpg');
            background-size: cover; /* Adjust as needed */
            background-repeat: no-repeat; /* Adjust as needed */
            background-position: center; /* Adjust as needed */
            background-attachment: fixed; /* Ensures the background image stays fixed during scroll */
        }
    </style>
</head>
<body>
    <nav class="navbar">
        <div class="brand">
            <a href="jobheadhome.jsp">JobHead</a>
        </div>
        <ul class="nav-links">
            <li><a href="jobheadhome.jsp"><i class="fas fa-home"></i> Home</a></li>
            <li><a href="addjob.jsf"><i class="fas fa-plus-circle"></i> Add Jobs</a></li>
            <li><a href="viewjobs.jsp"><i class="fas fa-list"></i> View Jobs</a></li>
            <li><a href="jhprofileform.jsp"><i class="fas fa-user-edit"></i> Profile Update</a></li>
            <li><a href="jhlogout.jsf"><i class="fas fa-sign-out-alt"></i> Logout</a></li>
        </ul>
    </nav>

    <div class="container">
        <header>
           <h1>Welcome <%=jobhead.getUsername()%></h1> 
        </header>
        <center>
       </h2> <a href="jslogin.jsf">Back</a><h2>
        </center>
    </div>
    
   
</body>
</html>