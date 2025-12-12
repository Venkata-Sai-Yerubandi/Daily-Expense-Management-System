package usercontroller;


import java.io.IOException;
import java.sql.SQLException;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import usermodel.ExpenseData;
import userservice.UserService;

@WebServlet("/piechart")
public class PieChartServlet extends HttpServlet {
    private UserService service = new UserService();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("id") == null) {
            response.sendRedirect(request.getContextPath() + "/userLogin.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("id");

        try {
            // fetch all expenses for the user (or use filtered method if you prefer)
            List<ExpenseData> expenses = service.getAllExpense(userId);

            // aggregate by category (preserve insertion order with LinkedHashMap)
            Map<String, Double> categoryTotals = new LinkedHashMap<>();
            for (ExpenseData e : expenses) {
                String cat = e.getCategory() != null ? e.getCategory() : "Unspecified";
                double amt = e.getAmount();
                categoryTotals.put(cat, categoryTotals.getOrDefault(cat, 0.0) + amt);
            }

            request.setAttribute("categoryTotals", categoryTotals);

        } catch (SQLException ex) {
            ex.printStackTrace();
            request.setAttribute("error", "Unable to load chart data: " + ex.getMessage());
        }

        request.getRequestDispatcher("/piechart.jsp").forward(request, response);
    }
}
