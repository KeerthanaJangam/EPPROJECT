<%@page import="com.klef.ep.models.Job"%>
<%@page import="java.util.List"%>
<%@page import="com.klef.ep.services.AdminService"%>
<%@page import="javax.naming.InitialContext"%>
<%
InitialContext context = new InitialContext();
AdminService adminservice = (AdminService)context.lookup("java:global/EPProject/AdminServiceImpl!com.klef.ep.services.AdminService");

List<Job> joblist = adminservice.viewjobs();
%>

<!DOCTYPE html>
<html>
<head>
    <title>View Jobs</title>
    <style>
        body {
            background-image: url('resources/images/coin.jpg');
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
    <h3 align="center"><u>View Jobs</u></h3>
    <div class="card-container">
        <%
        for (Job b : joblist) {
        %>
            <div class="card">
                <h4>Role Name: <%= b.getRolename() %></h4>
                <p>Role Type: <%= b.getRoletype() %></p>
                <p>Description: <%= b.getDescription() %></p>
                <p>Company: <%= b.getCompany() %></p>
                <p>Annual CTC: <%= b.getAnnualctc() %></p>
                <p>Graduation: <%= b.getGraduation() %></p>
                <p>Skill: <%= b.getSkill() %></p>
                <p>Location: <%= b.getLocation() %></p>
            </div>
        <%
        }
        %>
    </div>
</body>
</html>
