package in.backend;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/login")

public class LoginServlet extends HttpServlet{

protected void doPost(HttpServletRequest request,
HttpServletResponse response)
throws ServletException,IOException{

String email=request.getParameter("email");
String password=request.getParameter("password");

try{

Connection con=DBconnection.getConnection();

PreparedStatement ps=con.prepareStatement(
"select * from users where email=? and password=?");

ps.setString(1,email);
ps.setString(2,password);

ResultSet rs=ps.executeQuery();

if(rs.next())
{
response.sendRedirect("dashboard.jsp");
}
else
{
response.getWriter().println("Invalid Login");
}

}
catch(Exception e)
{
e.printStackTrace();
}

}

}