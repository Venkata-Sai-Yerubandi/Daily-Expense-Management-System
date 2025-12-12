package usercontroller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import userservice.UserService;

@WebServlet("/deleteExpense")

public class DeleteServlet extends HttpServlet {

	private UserService service = new UserService();

	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		HttpSession session = req.getSession(false);
		if (session == null || session.getAttribute("id") == null) {
			resp.sendRedirect("userLogin.jsp");
			return;
		}

		int userId = (int) session.getAttribute("id");
		int expenseNo = Integer.parseInt(req.getParameter("id"));

		try {
			boolean deleted = service.deleteExpense(userId, expenseNo);

			if (deleted) {
				resp.sendRedirect("dashboard");
			} else {
				req.setAttribute("error", "Failed to delete!");
				req.getRequestDispatcher("userdashboard.jsp").forward(req, resp);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
