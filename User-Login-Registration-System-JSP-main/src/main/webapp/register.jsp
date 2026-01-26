<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Register</title>
<style>
body{
   background:linear-gradient(120deg,#667eea,#764ba2);
   font-family:Segoe UI;
   display:flex;
   justify-content:center;
   align-items:center;
   height:100vh;
}
.card{
   background:white;
   padding:40px;
   width:350px;
   border-radius:15px;
   box-shadow:0 25px 45px rgba(0,0,0,.35);
}
h2{text-align:center;color:#764ba2;}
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
   background:#764ba2;
   color:white;
   border:none;
   border-radius:6px;
   cursor:pointer;
   font-size:16px;
}
button:hover{background:#4b2c74;}
a{text-decoration:none;color:#764ba2;font-weight:bold;}
</style>
</head>
<body>
<div class="card">
<h2>Register User</h2>

<form action="register" method="post">
   <input type="text" name="username" placeholder="Username" required>
   <input type="password" name="password" placeholder="Password" required>
   <input type="email" name="email" placeholder="Email" required>
   <button>Register</button>
</form>

<center style="margin-top:15px;">
<a href="login.jsp">Already user? Login</a>
</center>

</div>
</body>
</html>
