package usercontroller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import usermodel.ExpenseData;
import userservice.UserService;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private UserService service = new UserService();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // USER NOT LOGGED IN
        if (session == null || session.getAttribute("id") == null) {
            response.sendRedirect("userLogin.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("id");

        // ===== GET FILTER VALUES =====
        String category = request.getParameter("category");
        String date = request.getParameter("date");
        String min = request.getParameter("min");
        String max = request.getParameter("max");

        try {

            // ===== TOTAL LIMIT / SPENT =====
            double totalLimit = service.getMonthlyLimit(userId);
            double totalSpent = service.getTotalSpent(userId);
            double remaining = totalLimit - totalSpent;

            request.setAttribute("totalLimit", totalLimit);
            request.setAttribute("totalSpent", totalSpent);
            request.setAttribute("remaining", remaining);

            // ===== EXPENSE LIST (FILTER OR ALL) =====
            List<ExpenseData> expenses;

            boolean hasFilter = 
                    (category != null && !category.isEmpty()) ||
                    (date != null && !date.isEmpty()) ||
                    (min != null && !min.isEmpty()) ||
                    (max != null && !max.isEmpty());

            if (hasFilter) {
                expenses = service.filterExpenses(userId, category, date, min, max);
            } else {
                expenses = service.getAllExpense(userId);
            }

            request.setAttribute("expenses", expenses);

            // ===== CATEGORY TOTALS FOR PIE CHART =====
            Map<String, Double> categoryTotals = new HashMap<>();

            for (ExpenseData e : expenses) {
                String cat = e.getCategory();
                double amt = e.getAmount();
                categoryTotals.put(cat, categoryTotals.getOrDefault(cat, 0.0) + amt);
            }

            request.setAttribute("categoryTotals", categoryTotals);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        // FINALLY LOAD DASHBOARD JSP
        request.getRequestDispatcher("userdashboard.jsp").forward(request, response);
    }
}
