<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.codegnan.model.User" %>

<!DOCTYPE html>
<html>
<head>
<title>Users Dashboard</title>
<style>
body{
   background:#f4f6f9;
   font-family:Segoe UI;
   padding:30px;
}
h1{text-align:center;}
table{
   width:85%;
   margin:auto;
   border-collapse:collapse;
   background:white;
   box-shadow:0 15px 30px rgba(0,0,0,.15);
}
th{
   background:#343a40;
   color:white;
   padding:12px;
}
td{
   padding:10px;
   text-align:center;
}
tr:hover{background:#e3f2fd;}
button{
   padding:6px 12px;
   border:none;
   border-radius:4px;
   cursor:pointer;
}
.edit{background:#ffc107;}
.delete{background:#dc3545;color:white;}
a{
   margin:15px;
   display:inline-block;
   text-decoration:none;
   font-weight:bold;
}
</style>
</head>
<body>

<h1>Registered Users</h1>

<table border="1">
<tr>
<th>ID</th><th>Username</th><th>Email</th><th>Actions</th>
</tr>

<%
List<User> users = (List<User>)request.getAttribute("users");
for(User u: users){
%>
<tr>
<td><%=u.getId()%></td>
<td><%=u.getUsername()%></td>
<td><%=u.getEmail()%></td>
<td>
<form action="edit-user" method="get" style="display:inline">
<input type="hidden" name="id" value="<%=u.getId()%>">
<button class="edit">Edit</button>
</form>

<form action="delete-user" method="post" style="display:inline">
<input type="hidden" name="id" value="<%=u.getId()%>">
<button class="delete">Delete</button>
</form>
</td>
</tr>
<% } %>

</table>

<center>
<a href="logout">🚪 Logout</a>
</center>

</body>
</html>
