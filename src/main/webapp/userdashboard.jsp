<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, usermodel.ExpenseData" %>

<%
String context = request.getContextPath();

// Session Data
String userName = (String) session.getAttribute("name");
Object limitObj = session.getAttribute("expenseLimit");
double sessionLimit = (limitObj != null) ? Double.parseDouble(limitObj.toString()) : 0.0;

// Request Data from DashboardServlet
double totalLimit = request.getAttribute("totalLimit") != null
                    ? Double.parseDouble(request.getAttribute("totalLimit").toString())
                    : sessionLimit;

double totalSpent = request.getAttribute("totalSpent") != null
                    ? Double.parseDouble(request.getAttribute("totalSpent").toString())
                    : 0;

double remaining = request.getAttribute("remaining") != null
                    ? Double.parseDouble(request.getAttribute("remaining").toString())
                    : (totalLimit - totalSpent);

// Expense List
@SuppressWarnings("unchecked")
List<ExpenseData> expenseList = (List<ExpenseData>) request.getAttribute("expenses");

// % Used
double percentage = (totalLimit == 0) ? 0 : (totalSpent / totalLimit) * 100;

// Current Month
String currentMonth = new java.text.SimpleDateFormat("MMMM yyyy").format(new java.util.Date());

// Success message
String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Expense Dashboard</title>

    <link rel="stylesheet" type="text/css" href="<%=context%>/css/userdashboard.css">
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>

<body>

<header class="header-bar">
    <div class="left">
        <h1>Welcome, <%= userName != null ? userName : "User" %> 👋</h1>
        <p class="date">📅 <%= currentMonth %></p>
    </div>

    <div class="budget-info">
        Monthly Budget: ₹<%= totalLimit %>
    </div>
</header>


<!-- FILTER BOX -->
<div class="filter-box">
    <form action="dashboard" method="get">

        <input type="text" name="category" placeholder="Search Category"
               value="<%= request.getParameter("category") != null ? request.getParameter("category") : "" %>">

        <input type="date" name="date"
               value="<%= request.getParameter("date") != null ? request.getParameter("date") : "" %>">

        <input type="number" name="min" placeholder="Min Amount"
               value="<%= request.getParameter("min") != null ? request.getParameter("min") : "" %>">

        <input type="number" name="max" placeholder="Max Amount"
               value="<%= request.getParameter("max") != null ? request.getParameter("max") : "" %>">

        <button type="submit">🔍 Filter</button>

        <a href="<%=context%>/dashboard" class="reset-btn">🔄 Reset</a>
    </form>
</div>


<!-- SUMMARY CARDS -->
<section class="summary">
    <div class="card">💰 Month Limit: ₹<%= totalLimit %></div>
    <div class="card">💸 Total Spent: ₹<%= totalSpent %></div>
    <div class="card">💵 Remaining: ₹<%= remaining %></div>
</section>




<div class="button-group">
    <a href="editbudget.jsp" class="edit-btn">✏️ Edit Budget</a>
    <a href="<%= request.getContextPath() %>/piechart" class="chart-btn">📊 View Pie Chart</a>
</div>


<!-- Exceeding Limit Alert -->
<%
if (totalSpent > totalLimit) {
%>
<div style="color: red; font-weight: bold; margin: 10px 0;">
    ⚠️ You have exceeded your monthly expense limit!
</div>
<%
}
%>

<!-- Success Message -->
<%
if (message != null) {
%>
<div style="color: green; font-weight: bold; margin: 10px 0;">
    <%= message %>
</div>
<%
}
%>


<!-- ADD EXPENSE FORM -->
<section class="add-section">
    <h3>➕ Add New Expense</h3>

    <form action="addexpense" method="post" class="add-form">
        <input type="text" name="category" placeholder="Category" required>
        <input type="number" name="amount" placeholder="Amount (₹)" step="0.01" required>
        <input type="date" name="date" required>
        <input type="text" name="note" placeholder="Note (optional)">

        <button type="submit">Add Expense</button>
    </form>
</section>


<!-- EXPENSE TABLE -->
<section class="table-section">
    <table>
        <thead>
            <tr>
                <th>#</th>
                <th>Category</th>
                <th>Amount</th>
                <th>Date</th>
                <th>Note</th>
                <th>Remaining (₹)</th>
                <th>Actions</th>
            </tr>
        </thead>

        <tbody>
            <%
            if (expenseList != null && !expenseList.isEmpty()) {
                int count = 1;
                double runningTotal = totalLimit;

                for (ExpenseData e : expenseList) {
                    runningTotal -= e.getAmount();
            %>

            <tr>
                <td><%= count++ %></td>
                <td><%= e.getCategory() %></td>
                <td>₹<%= e.getAmount() %></td>
                <td><%= e.getDate() %></td>
                <td><%= e.getNote() %></td>
                <td><%= String.format("%.2f", runningTotal) %></td>

                <td>
                    <a href="editExpense?id=<%=e.getExpenseNo()%>" class="edit">✏️ Edit</a>

                    <a href="deleteExpense?id=<%=e.getExpenseNo()%>" 
                       class="delete-btn"
                       onclick="return confirm('Do you really want to delete this expense?');">
                        🗑 Delete
                    </a>
                </td>
            </tr>

            <%
                }
            } else {
            %>

            <tr>
                <td colspan="7">No expenses added yet.</td>
            </tr>

            <% } %>

        </tbody>
    </table>
</section>


<!-- FOOTER SUMMARY -->
<section class="footer-summary">
    <p><b>Total Limit:</b> ₹<%= totalLimit %> |
       <b>Total Spent:</b> ₹<%= totalSpent %> |
       <b>Remaining:</b> ₹<%= remaining %></p>

    <div class="progress">
        <div class="progress-bar" style="width:<%= percentage %>%"></div>
    </div>

    <p class="progress-text"><%= String.format("%.0f", percentage) %>% Used</p>
</section>
<div class="exit-container">
    <a href="<%= request.getContextPath() %>/index.html" class="exit-btn">🚪 Exit</a>
</div>

</body>
</html>
