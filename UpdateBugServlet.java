package in.backend;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/updateBug")

public class UpdateBugServlet extends HttpServlet{

protected void doGet(HttpServletRequest request,
HttpServletResponse response)
throws ServletException,IOException{

int id=Integer.parseInt(request.getParameter("id"));
String status=request.getParameter("status");

try{

Connection con=DBconnection.getConnection();

PreparedStatement ps=con.prepareStatement(
"update bugs set status=? where id=?");

ps.setString(1,status);
ps.setInt(2,id);

ps.executeUpdate();

response.sendRedirect("viewBugs.jsp");

}
catch(Exception e)
{
e.printStackTrace();
}

}

}
