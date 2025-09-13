<%@page import="com.klef.ep.models.Job"%>
<%@page import="java.util.List"%>
<%@page import="com.klef.ep.services.JobService"%>
<%@page import="javax.naming.InitialContext"%>

<%

InitialContext context = new InitialContext();
JobService jobService = (JobService)context.lookup("java:global/EPProject/JobServiceImpl!com.klef.ep.services.JobService");

List<Job> jobList = jobService.viewjobs();

%>

<!DOCTYPE html>
<html>
<head>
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
            background-image: url('resources/images/viewj.jpeg');
            background-size: cover; /* Adjust as needed */
            background-repeat: no-repeat; /* Adjust as needed */
            background-position: center; /* Adjust as needed */
            background-attachment: fixed; /* Ensures the background image stays fixed during scroll */
        }
    </style>



  <title>View All Jobs</title>
  <link rel="stylesheet" href="resources/css/viewjobs.css"> </head>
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
    
    
  <h1 align="center">View All Jobs</h1>

  <div class="job-container">
    <% for (Job job : jobList) { %>
      <div class="job-card">
        <h3><%= job.getRolename() %></h3>
        <p><%= job.getRoletype() %></p>
        <p><b>Company:</b> <%= job.getCompany() %></p>
        <p><b>Salary:</b> <%= job.getAnnualctc() %></p>
        <p><b>Graduation:</b> <%= job.getGraduation() %></p>
        <p><b>Skills:</b> <%= job.getSkill() %></p>
        <p><b>Location:</b> <%= job.getLocation() %></p>
      </div>
    <% } %>
  </div>

</body>
</html>