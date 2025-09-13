<%@page import="javax.naming.InitialContext"%>
<%@page import="java.util.List"%>
<%@page import="javax.ejb.EJB"%>
<%@page import="com.klef.ep.services.JobHeadService"%>
<%@page import="com.klef.ep.models.JobHead"%>


<%
JobHead jh = (JobHead) session.getAttribute("jh");
%>
<html>
<head>
<title>JobHead Profile Home</title>
</head>
<center>
<form method="post"  action="jhprofileupdate.jsp">
<table align="center">
<tr>
    <td><b>ID</b></td>
    <td>
        <input type="number" name="id"  value="<%=jh.getCid() %>" readonly required>
    </td>
</tr>
<tr><td></td></tr>
<tr>
    <td><b>Enter Username</b></td>
    <td>
        <input type="text" name="username" value="<%=jh.getUsername() %>" required>
    </td>
</tr>
<tr><td></td></tr>
<tr>
    <td><b>Enter Company</b></td>
    <td>
        <input type="text" name="company" value="<%=jh.getCompany() %>" step="0.1" required>
    </td>
</tr>
<tr><td></td></tr>
<tr>
    <td><b>Enter Email</b></td>
    <td>
        <input type="email" name="email" value="<%=jh.getEmail() %>" required>
    </td>
</tr>
<tr><td></td></tr>
<tr>
    <td><b>Enter Password</b></td>
    <td>
        <input type="password" name="password" value="<%=jh.getPassword() %>" required>
    </td>
</tr>
<tr><td></td></tr>
<tr>
    <td><b>Enter Contact</b></td>
    <td>
        <input type="number" name="contact" value="<%=jh.getContact() %>" required>
    </td>
</tr>
<tr><td></td></tr>
<tr><td></td></tr>
<tr align="center">
    <td>
        <input type="submit" value="Update" required>
    </td>
    <td>
        <input type="reset" value="Clear" required>
    </td>
</tr>
</table>
</form>

</center>
</body>
</html>