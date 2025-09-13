<%@page import="javax.naming.InitialContext"%>
<%@page import="java.util.List"%>
<%@page import="javax.ejb.EJB"%>
<%@page import="com.klef.ep.services.JobSeekerService"%>
<%@page import="com.klef.ep.models.JobSeeker" %>
<%
JobSeeker js = (JobSeeker) session.getAttribute("js");
if(js==null)
{
	response.sendRedirect("sessionexpiry.html");
}
%>
<html>
<head>
<title>JobSeeker Home</title>
</head>
<body bgcolor="lightblue">
<h3 align='center'>Job Seeker Home</h3>
<a href="jshome.jsp">Home</a>&nbsp;&nbsp;&nbsp;
<a href="applyjobs.jsf">Apply</a>
<br/><br/>
I am in JobSeeker Home
</body>
</html>

