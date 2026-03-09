<%@ page import="java.sql.*" %>
<%@ page import="in.backend.DBconnection" %>

<!DOCTYPE html>
<html>

<head>

<title>View Bugs</title>

<script src="https://cdn.tailwindcss.com"></script>

</head>

<body class="bg-gray-100 p-10">

<h1 class="text-2xl font-bold mb-6">Bug List</h1>

<table class="table-auto border w-full bg-white">

<tr class="bg-gray-200">

<th class="p-2">ID</th>
<th class="p-2">Title</th>
<th class="p-2">Priority</th>
<th class="p-2">Status</th>
<th class="p-2">Action</th>

</tr>

<%

Connection con = DBconnection.getConnection();

Statement st = con.createStatement();

ResultSet rs = st.executeQuery("select * from bugs");

while(rs.next())
{

%>

<tr>

<td class="p-2"><%=rs.getInt(1)%></td>
<td class="p-2"><%=rs.getString(2)%></td>
<td class="p-2"><%=rs.getString(4)%></td>
<td class="p-2"><%=rs.getString(5)%></td>

<td class="p-2">

<a href="updateBug?id=<%=rs.getInt(1)%>&status=Closed"
class="text-blue-500">Close</a>

|

<a href="deleteBug?id=<%=rs.getInt(1)%>"
class="text-red-500">Delete</a>

</td>

</tr>

<%
}
%>

</table>

</body>
</html>