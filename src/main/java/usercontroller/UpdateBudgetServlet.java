package usercontroller;



import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.SQLException;
import userservice.UserService;

@WebServlet("/updateBudget")
public class UpdateBudgetServlet extends HttpServlet {

    private UserService service = new UserService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("id") == null) {
            response.sendRedirect("userLogin.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("id");
        int newLimit = Integer.parseInt(request.getParameter("newLimit"));

        try {
            boolean updated = service.updateMonthlyLimit(userId, newLimit);

            if (updated) {
                session.setAttribute("expenseLimit", newLimit); // update session
                response.sendRedirect("dashboard");
            } else {
                response.getWriter().println("Error updating limit.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
