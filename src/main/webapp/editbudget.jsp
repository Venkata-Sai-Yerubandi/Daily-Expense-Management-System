<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Monthly Budget</title>
</head>
<body style="font-family:Arial; background:#f2f2f2; padding:40px; text-align:center;">

<h2>Edit Monthly Budget</h2>

<form action="updateBudget" method="post" 
      style="background:white; padding:20px; margin:auto; width:300px; 
      border-radius:10px; box-shadow:0 2px 8px rgba(0,0,0,0.2);">

    <label>New Monthly Limit:</label><br>
    <input type="number" name="newLimit" required 
           style="padding:8px; margin-top:10px; width:90%;"><br><br>

    <button type="submit" 
            style="background:#28a745; color:white; padding:10px 16px; border:none; 
            border-radius:6px; cursor:pointer;">
            Update Limit
    </button>
</form>

</body>
</html>
