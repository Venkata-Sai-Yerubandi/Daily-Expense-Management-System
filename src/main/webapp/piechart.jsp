
<%@ page import="java.util.*" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>





<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Category Pie Chart</title>

    <!-- load Chart.js -->
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>

    <!-- link separated CSS -->
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/piechart.css">
</head>

<body>

<!-- Back Button -->
<a href="<%= request.getContextPath() %>/dashboard" class="back-btn">⬅ Back to Dashboard</a>

<!-- Chart Container -->
<div class="chart-box">
    <h2>Category-wise Expense Distribution</h2>
    <canvas id="expensePieChart" width="360" height="360"></canvas>
</div>

<!-- Build Pie Chart Data -->
<%
    Map<String, Double> map = (Map<String, Double>) request.getAttribute("categoryTotals");

    String labels = "";
    String values = "";

    if (map != null && !map.isEmpty()) {
        for (Iterator<String> it = map.keySet().iterator(); it.hasNext();) {
            String c = it.next();
            labels += "'" + c.replace("'", "\\'") + "'";
            values += map.get(c);
            if (it.hasNext()) { labels += ","; values += ","; }
        }
    }
%>

<!-- Chart Script -->
<script>
const ctx = document.getElementById('expensePieChart').getContext('2d');

const labels = [ <%= labels %> ];
const dataValues = [ <%= values %> ];

if (dataValues.length === 0) {
    ctx.font = "16px Arial";
    ctx.fillStyle = "#666";
    ctx.fillText("No expense data to show", 80, 180);
} else {
    new Chart(ctx, {
        type: 'pie',
        data: {
            labels: labels,
            datasets: [{
                data: dataValues,
                backgroundColor: [
                    '#ff6384','#36a2eb','#ffcd56','#4bc0c0','#9966ff',
                    '#ff9f40','#8dd3c7','#bebada','#fb8072','#80b1d3'
                ]
            }]
        },
        options: {
            responsive: true,
            plugins: {
                legend: { position: 'bottom' }
            }
        }
    });
}
</script>

</body>
</html>
