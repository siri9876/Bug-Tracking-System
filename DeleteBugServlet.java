package in.backend;


import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/deleteBug")

public class DeleteBugServlet extends HttpServlet{

protected void doGet(HttpServletRequest request,
HttpServletResponse response)
throws ServletException,IOException{

int id=Integer.parseInt(request.getParameter("id"));

try{

Connection con=DBconnection.getConnection();

PreparedStatement ps=con.prepareStatement(
"delete from bugs where id=?");

ps.setInt(1,id);

ps.executeUpdate();

response.sendRedirect("viewBugs.jsp");

}
catch(Exception e)
{
e.printStackTrace();
}

}

}