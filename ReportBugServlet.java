package in.backend;


import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/reportBug")

public class ReportBugServlet extends HttpServlet{

protected void doPost(HttpServletRequest request,
HttpServletResponse response)
throws ServletException,IOException{

String title=request.getParameter("title");
String description=request.getParameter("description");
String priority=request.getParameter("priority");

try{

Connection con=DBconnection.getConnection();

PreparedStatement ps=con.prepareStatement(
"insert into bugs(title,description,priority,status) values(?,?,?,?)");

ps.setString(1,title);
ps.setString(2,description);
ps.setString(3,priority);
ps.setString(4,"Open");

ps.executeUpdate();

response.sendRedirect("viewBugs.jsp");

}
catch(Exception e)
{
e.printStackTrace();
}

}

}
