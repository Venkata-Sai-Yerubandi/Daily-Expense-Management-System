package usercontroller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import usermodel.ExpenseData;
import userservice.UserService;

@WebServlet("/addexpense")
public class addExpense extends HttpServlet {
	private UserService service = new UserService();

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// ✅ 1. Get user session
		HttpSession session = request.getSession(false); // Don't create a new session
		if (session == null || session.getAttribute("id") == null) {
			response.sendRedirect("userLogin.jsp");
			return;
		}
		Integer userId = (Integer) session.getAttribute("id");
	

		// ✅ 2. Read expense form parameters
		String category = request.getParameter("category");
		String amountStr = request.getParameter("amount");
		String date = request.getParameter("date");
		String note = request.getParameter("note");

		double amount = 0;
		try {
			amount = Double.parseDouble(amountStr);
		} catch (NumberFormatException e) {
			e.printStackTrace();
		}
		ExpenseData expense = new ExpenseData(userId, category, amount, date, note);

		try {
			// ✅ 4. Add expense to DB
			boolean isAdded = service.addValidate(expense);
		

			
			

			if (isAdded) {
				
			// ✅ Redirect instead of forward
				 
				// ✅ 5. Fetch updated data for dashboard
				 // Optional: store success message in session
			    session.setAttribute("message", "Expense added successfully!");
				double totalLimit = service.getMonthlyLimit(userId);
				double totalSpent = service.getTotalSpent(userId);
				double remaining = totalLimit - totalSpent;
				List<ExpenseData> expenseList = service.getAllExpense(userId);

				// ✅ 6. Set attributes to send to JSP
				request.setAttribute("totalLimit", totalLimit);
				request.setAttribute("totalSpent", totalSpent);
				request.setAttribute("remaining", remaining);
				request.setAttribute("expenses", expenseList);

				// ✅ 7. Optional success message
				// request.setAttribute("message", "Expense added successfully!");
				// ✅ 8. Forward to dashboard.jsp
				 response.sendRedirect("dashboard");
				    return;
				// request.getRequestDispatcher("userdashboard.jsp").forward(request, response);
				 
			} else {
				request.setAttribute("error", "Failed to add expense. Try again!");
				request.getRequestDispatcher("userdashboard.jsp").forward(request, response);
			}

		} catch (SQLException e) {
			e.printStackTrace();
			request.setAttribute("error", "Database error: " + e.getMessage());
			request.getRequestDispatcher("userdashboard.jsp").forward(request, response);
		}
		
	}
}
