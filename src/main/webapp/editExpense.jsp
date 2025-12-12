<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="usermodel.ExpenseData" %>
<%@ page import="userservice.UserService" %>
<%@ page import="java.sql.SQLException" %>

<%
// expense_no is passed as ?id=NUMBER
int expense_no = Integer.parseInt(request.getParameter("id"));

// userId from session
int userId = (int) session.getAttribute("id");

// Get expense object set by servletExpenseDataa expense = ExpenseDataa) request.getAttribute("expense");
    ExpenseData expense = (ExpenseData) request.getAttribute("expense");
%>


<!DOCTYPE html>
<html>
<head>
    <title>Edit Expense</title>
  
   <link rel="stylesheet" href="${pageContext.request.contextPath}/css/editExpense.css">
   
   <body>

    <div class="edit-card">
    <h2>Edit Expense</h2>

    <form action="updateExpense" method="post">

        <input type="hidden" name="expenseNo" value="<%= expense.getExpenseNo() %>">

        <div class="input-group">
            <label>Category</label>
            <input type="text" name="category" value="<%= expense.getCategory() %>" required>
        </div>

        <div class="input-group">
            <label>Amount</label>
            <input type="number" name="amount" step="0.01" value="<%= expense.getAmount() %>" required>
        </div>

        <div class="input-group">
            <label>Date</label>
            <input type="date" name="date" value="<%= expense.getDate() %>" required>
        </div>

        <div class="input-group">
            <label>Note</label>
            <input type="text" name="note" value="<%= expense.getNote() %>">
        </div>

        <button type="submit" class="update-btn">Update</button>

    </form>

    <a href="dashboard" class="back-btn">⬅ Back</a>
  </div>

</body>
</head>
</html>

