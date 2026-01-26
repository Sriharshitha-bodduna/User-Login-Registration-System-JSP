<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.codegnan.model.User" %>
<%
User user = (User)request.getAttribute("user");
%>
<!DOCTYPE html>
<html>
<head>
<title>Edit User</title>
<style>
body{
   background:linear-gradient(120deg,#ffb347,#ffcc33);
   font-family:Segoe UI;
   display:flex;
   justify-content:center;
   align-items:center;
   height:100vh;
}
.box{
   background:white;
   padding:35px;
   width:360px;
   border-radius:15px;
   box-shadow:0 20px 40px rgba(0,0,0,.25);
   border-top:6px solid #ef6c00;
}
h2{text-align:center;color:#ef6c00;}
input{
   width:100%;
   padding:10px;
   margin:8px 0;
   border-radius:6px;
   border:1px solid #ccc;
}
button{
   width:100%;
   padding:10px;
   margin-top:15px;
   background:#ef6c00;
   color:white;
   border:none;
   border-radius:6px;
   cursor:pointer;
}
button:hover{
   background:#e65100;
   transform:scale(1.05);
}
</style>
</head>
<body>

<div class="box">
<h2>Edit User</h2>
<form action="edit-user" method="post">
<input type="hidden" name="id" value="<%=user.getId()%>">

<input type="text" name="username" value="<%=user.getUsername()%>" required>
<input type="password" name="password" value="<%=user.getPassword()%>" required>
<input type="email" name="email" value="<%=user.getEmail()%>" required>

<button>Update User</button>
</form>
</div>

</body>
</html>
