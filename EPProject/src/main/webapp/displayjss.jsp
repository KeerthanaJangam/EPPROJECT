<%@page import="com.klef.ep.models.JobSeeker"%>
<%@page import="com.klef.ep.services.AdminService"%>
<%@page import="javax.naming.InitialContext"%>
<%@ page import="java.util.*"%>

<%

InitialContext context = new InitialContext();
AdminService adminservice = (AdminService)context.lookup("java:global/EPProject/AdminServiceImpl!com.klef.ep.services.AdminService");

List<JobSeeker> jslist = adminservice.viewalljss();
%>

<!DOCTYPE html>
<html>
<head>
    <title>View All JobSeekers</title>
    <style>
        body {
            background-image: url('resources/images/dis.jpg');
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

        .card-container {
            display: flex;
            flex-wrap: wrap;
            justify-content: center;
            gap: 20px;
            padding: 20px;
        }

        .card {
            background-color: #f9f9f9;
            border: 1px solid #ccc;
            border-radius: 8px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
            padding: 20px;
            width: 300px;
        }

        .card h4 {
            margin: 0 0 10px;
            font-size: 18px;
        }

        .card p {
            margin: 5px 0;
            font-size: 16px;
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
    <h3 align="center"><u>View All JobSeekers</u></h3>
    <div class="card-container">
        <%
        for(JobSeeker js : jslist) {
        %>
            <div class="card">
                <h4>ID: <%= js.getId() %></h4>
                <p>Name: <%= js.getName() %></p>
                <p>Gender: <%= js.getGender() %></p>
                <p>Salary: <%= js.getSalary() %></p>
                <p>Email: <%= js.getEmail() %></p>
                <p>Contact No: <%= js.getContact() %></p>
            </div>
        <%
        }
        %>
    </div>
</body>
</html>
