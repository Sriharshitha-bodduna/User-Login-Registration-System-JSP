<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Login</title>
<style>
body{
   background:linear-gradient(120deg,#0f2027,#203a43,#2c5364);
   font-family:Segoe UI;
   display:flex;
   justify-content:center;
   align-items:center;
   height:100vh;
}
.card{
   background:white;
   padding:40px;
   width:330px;
   border-radius:15px;
   box-shadow:0 25px 45px rgba(0,0,0,.35);
}
h2{text-align:center;color:#203a43;}
input{
   width:100%;
   padding:10px;
   margin:10px 0;
   border-radius:6px;
   border:1px solid #ccc;
}
button{
   width:100%;
   padding:10px;
   background:#203a43;
   color:white;
   border:none;
   border-radius:6px;
   cursor:pointer;
   font-size:16px;
}
button:hover{background:#0f2027;}
a{text-decoration:none;color:#203a43;font-weight:bold;}
.error{color:red;text-align:center;}
</style>
</head>
<body>
<div class="card">
<h2>Login</h2>

<% if(request.getParameter("error")!=null){ %>
   <div class="error">Invalid Username or Password</div>
<% } %>

<form action="login" method="post">
   <input type="text" name="username" placeholder="Username" required>
   <input type="password" name="password" placeholder="Password" required>
   <button>Login</button>
</form>

<center style="margin-top:15px;">
<a href="register.jsp">New User? Register</a>
</center>
</div>
</body>
</html>
