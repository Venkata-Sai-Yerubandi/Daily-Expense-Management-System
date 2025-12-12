package usercontroller;

import java.sql.SQLException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import usermodel.User;
import userservice.UserService;



@WebServlet("/adminLoginServlet")
public class AdminLoginServlet extends HttpServlet {
	private UserService service = new UserService();
       public void doPost(HttpServletRequest request, HttpServletResponse response) {
    	   
    	   String email=request.getParameter("email");
    	   String password=request.getParameter("password");
    	   
    	   User adminUser=new User(email,password);
    	   

   		boolean adminValidate = false;
   		try {
   			adminValidate = service.validateAdmin(adminUser);
   		} catch (SQLException e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   		}

   		if (adminValidate) {
   			System.out.println("succesful");
   		} else {
   			   
            System.out.println("unsucessful");
   		}
    	   
    	   
    	   
    	   
       }
}
