package usercontroller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import usermodel.ExpenseData;
import userservice.UserService;

@WebServlet("/updateExpense")
public class UpdateExpense extends HttpServlet {

    private UserService service = new UserService();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("id") == null) {
            resp.sendRedirect("userLogin.jsp");
            return;
        }

        int userId = (int) session.getAttribute("id");
        int expenseNo = Integer.parseInt(req.getParameter("expenseNo"));
        String category = req.getParameter("category");
        double amount = Double.parseDouble(req.getParameter("amount"));
        String date = req.getParameter("date");
        String note = req.getParameter("note");

        ExpenseData exp = new ExpenseData(userId, category, amount, date, note);
        exp.setExpense_no(expenseNo);

        try {
            boolean updated = service.updateExpense(exp);

            if (updated) {
                resp.sendRedirect("dashboard");
            } else {
                req.setAttribute("error", "Update failed!");
                req.getRequestDispatcher("editExpense.jsp").forward(req, resp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

