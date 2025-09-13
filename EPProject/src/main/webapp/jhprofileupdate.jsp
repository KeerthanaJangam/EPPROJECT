<%@page import="com.klef.ep.models.JobHead"%>
<%@page import="com.klef.ep.services.JobHeadService"%>
<%@page import="javax.naming.InitialContext"%>


<%
int x=Integer.parseInt(request.getParameter("id"));
String username=request.getParameter("username");
String company=request.getParameter("company");
String email=request.getParameter("email");
String password=request.getParameter("password");
String contact=request.getParameter("contact");

InitialContext context = new InitialContext();
JobHeadService jobheadService = (JobHeadService) context.lookup("java:global/EPProject/JobHeadServiceImpl!com.klef.ep.services.JobHeadService");

JobHead j=jobheadService.viewjhbyid(x);

if(j!=null)
{
JobHead jh=new JobHead();

jh.setUsername(username);
jh.setCompany(company);
jh.setEmail(email);
jh.setPassword(password);
jh.setContact(contact); 

jobheadService.updatejobhead(jh);

JobHead jobhead=jobheadService.viewjhbyid(x);

session.setAttribute("jh",jobhead);
out.println("Profile updated successfully.");
}
else
{
	out.println("ID not found");
}
%>