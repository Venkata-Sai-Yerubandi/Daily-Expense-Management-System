package usercontroller;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import usermodel.User;
import userservice.UserService;

@WebServlet("/userlogin")
public class UserLoginServlet extends HttpServlet {
    private UserService service = new UserService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            User loginValidate = service.validateUser(email, password);

            if (loginValidate != null) {
                HttpSession session = request.getSession();
                session.setAttribute("email", loginValidate.getEmail());
                session.setAttribute("name", loginValidate.getName());
                session.setAttribute("id", loginValidate.getId());
                session.setAttribute("expenseLimit", loginValidate.getExpenseLimit());

                // Optional: preload spent amount for quick access
                int spent = (int) service.getTotalSpent(loginValidate.getId());
                
                session.setAttribute("spent", spent);

                // ✅ Redirect to dashboard to avoid POST resubmission
                response.sendRedirect("dashboard");

            } else {
                // Invalid login — redirect with error flag
                response.sendRedirect("userLogin.jsp?error=1");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("userLogin.jsp?error=2");
        }
    }
}