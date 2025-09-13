<%@page import="java.sql.*"%>
<%

String email = request.getParameter("email");
String description = request.getParameter("description");

try {
    // Load the JDBC driver
    Class.forName("com.mysql.cj.jdbc.Driver");
    System.out.println("Driver Class loaded");
    
    // Establish the connection
    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/projectdb", "root", "root");
    System.out.println("Connection Established");
    
    // Prepare and execute the SQL statement
    PreparedStatement pstmt = con.prepareStatement("INSERT INTO contact_table (email, description) VALUES (?, ?)");
    pstmt.setString(1, email);
    pstmt.setString(2, description);
    
    pstmt.executeUpdate();
    
    // Close resources
    pstmt.close();
    con.close();
    
    out.println("Record inserted successfully");
} catch (Exception e) {
    out.println("Error: " + e.getMessage());
    e.printStackTrace();
}

%>
