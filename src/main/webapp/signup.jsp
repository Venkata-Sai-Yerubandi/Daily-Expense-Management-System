<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Signup | Expense Tracker</title>
    <link rel="stylesheet" href="signup.css">
</head>
<body>
    <div class="signup-container">
        <h2>Create Your Account</h2>
        <p>Sign up to start tracking your daily expenses easily!</p>

        <form action="usersignup" method="post" class="signup-form">
            <label>Full Name</label>
            <input type="text" name="name" placeholder="Enter your name" required>

            <label>Email</label>
            <input type="email" name="email" placeholder="Enter your email" required>
            
            <label>Expense Limit</label>
            <input type="text" name="expenselimit" required placeholder="Enter your monthly expense limit">

            <label>Password</label>
            <input type="password" name="password" placeholder="Create password" required>

            <label>Confirm Password</label>
            <input type="password" name="confirmPassword" placeholder="Re-enter password" required>

            <input type="submit" value="Sign Up" class="btn">

            <p class="login-text">Already have an account? <a href="userLogin.jsp">Login</a></p>
        </form>
    </div>
</body>
</html>
