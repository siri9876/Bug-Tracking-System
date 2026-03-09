package in.backend;


import java.sql.*;

public class DBconnection {

public static Connection getConnection()
{
Connection con=null;

try{

Class.forName("com.mysql.cj.jdbc.Driver");

con=DriverManager.getConnection(
"jdbc:mysql://localhost:3306/bugtracker",
"root",
"MyNewPassword123");

}
catch(Exception e)
{
e.printStackTrace();
}

return con;

}

}
