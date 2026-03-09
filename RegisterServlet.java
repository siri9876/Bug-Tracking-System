package in.backend;


import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/register")

public class RegisterServlet extends HttpServlet{

protected void doPost(HttpServletRequest request,
HttpServletResponse response)
throws ServletException,IOException{

String name=request.getParameter("name");
String email=request.getParameter("email");
String password=request.getParameter("password");

try{

Connection con=DBconnection.getConnection();

PreparedStatement ps=con.prepareStatement(
"insert into users values(?,?,?)");

ps.setString(1,name);
ps.setString(2,email);
ps.setString(3,password);

ps.executeUpdate();

response.sendRedirect("login.jsp");

}
catch(Exception e)
{
e.printStackTrace();
}

}

}