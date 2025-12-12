package usercontroller;

import java.io.IOException;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import usermodel.ExpenseData;
import userservice.UserService;

@WebServlet("/editExpense")
public class EditExpense extends HttpServlet {
	
	private int expenseNo;

	public int getExpenseNo() { return expenseNo; }
	public void setExpenseNo(int expenseNo) { this.expenseNo = expenseNo; }
	



    UserService service = new UserService();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
           throws ServletException, IOException {
    	

        int expenseNo = Integer.parseInt(req.getParameter("id"));
        int userId = (int) req.getSession().getAttribute("id");
    	


        try {
            ExpenseData exp = service.getExpenseById(userId, expenseNo);
            req.setAttribute("expense", exp);
            req.getRequestDispatcher("editExpense.jsp").forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

