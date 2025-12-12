package usercontroller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import usermodel.User;
import userservice.UserService;

@WebServlet("/usersignup")
public class UserSignUpServlet extends HttpServlet{
	 UserService service = new UserService();
	public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		int expenseLimit = Integer.parseInt(request.getParameter("expenselimit"));
System.out.println(password);
		User signupUser=new User(name,email,expenseLimit,password);
		System.out.println(signupUser.getPassword());
		boolean userValidate = false;
		try {
			userValidate = service.validateSignUpUser(signupUser);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		if (userValidate) {
		
			 HttpSession session = request.getSession();
			 session.setAttribute("email", email);
            session.setAttribute("name", email.split("@")[0]);
            response.sendRedirect("userdashboard.jsp");
		} else {
			  
            System.out.println("signupuser not succesful");
		}
		
		
	}
	
        
}
