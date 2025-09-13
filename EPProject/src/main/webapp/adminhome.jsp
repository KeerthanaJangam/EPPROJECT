<%@page import="com.klef.ep.models.Admin"%>
<%@page import="com.klef.ep.models.JobHead"%>
<%@page import="javax.naming.InitialContext"%>
<%@page import="java.util.List"%>
<%@page import="javax.ejb.EJB"%>
<%
Admin admin = (Admin) session.getAttribute("admin");
%>
<!DOCTYPE html>
<html>
<head>
<center>
<h2>Admin Home</h2>
</center>

    <title>Admin Home</title>
    <style>
        body {
            background-image: url('resources/images/ibg.jpg');
            background-size: cover;
            background-repeat: no-repeat;
            background-attachment: fixed;
            font-family: Arial, sans-serif;
            color: #333;
        }

        nav {
            background-color: #333;
            overflow: hidden;
        }

        nav a {
            float: left;
            display: block;
            color: white;
            text-align: center;
            padding: 14px 20px;
            text-decoration: none;
            font-size: 17px;
        }

        nav a:hover {
            background-color: #ddd;
            color: black;
        }

        .container {
            padding: 20px;
        }

        .welcome-message {
            font-size: 20px;
            margin-top: 20px;
        }
    </style>
</head>
<body>
    <nav>
        <a href="adminhome.jsp">Home</a>
        <a href="displayjss.jsp">View All JobSeekers</a>
        <a href="jobheaddisplay.jsp">View Jobs</a>
        <a href="adminlogin.jsf">Logout</a>
    </nav>
    <div class="container">
        <div class="welcome-message">
            Welcome <%= admin.getUsername() %>
        </div>
    </div>
</body>
</html>
