<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>User Login</title>
  <link rel="stylesheet" href="userLogin.css">
</head>
<body>
    <div class="login-container">
        <h2>User Login</h2>
        <form action="userlogin" method="post">
            <input type="hidden" name="loginType" value="user">
            <label>Email</label>
            <input type="email" name="email" required placeholder="Enter your email">
            <label>Password</label>
            <input type="password" name="password" required placeholder="Enter your password">
           
            <button type="submit">Login</button>
            <p>Don’t have an account? <a href="signup.jsp">Sign Up</a></p>
        </form>
    </div>
</body>
</html>