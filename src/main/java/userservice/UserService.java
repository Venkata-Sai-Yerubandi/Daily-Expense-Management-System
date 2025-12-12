package userservice;

import java.sql.SQLException;
import java.util.List;

import userdao.UserDao;
import usermodel.User;
import usermodel.ExpenseData;
import usercontroller.addExpense;

public class UserService {
         UserDao userdao=new UserDao();
	public boolean validateAdmin(User adminUser) throws SQLException {
		if ((adminUser.getEmail() == null) || (adminUser.getPassword() == null)) {
			return false;
		}
		return userdao.validateAdmin(adminUser);
    }
	
	public User validateUser(String email,String password) throws SQLException {
		if ((email == null) || (password == null)) {
			return null;
		}
		return userdao.validateUser(email, password);
    }
	public boolean validateSignUpUser(User signupUser) throws SQLException {
		if ((signupUser.getName()==null)||(signupUser.getEmail() == null) ||(signupUser.getExpenseLimit()==0)|| (signupUser.getPassword() == null)) {
			
			
			return false;
		}
		
		return userdao. insertUser(signupUser);
		
    }
	
	public boolean addValidate(ExpenseData expense) throws SQLException {
		
		
			return userdao.addExpense(expense);
		}
	public double getMonthlyLimit(int userId) throws SQLException {
	    return  userdao.getMonthlyLimit(userId);
	}

	public double getTotalSpent(int userId) throws SQLException {
	    return userdao.getTotalSpent(userId);
	}

	public List<ExpenseData> getAllExpense(int userId) throws SQLException {
	    return userdao.getAllExpenses(userId);
	}
	
	public ExpenseData getExpenseById(int userId, int expenseNo) throws SQLException {
	    return userdao.getExpenseById(userId, expenseNo);
	}
	public boolean updateExpense(ExpenseData e) throws SQLException {
	    return userdao.updateExpense(e);
	}
	public boolean deleteExpense(int userId, int expenseNo) throws SQLException {
	    return userdao.deleteExpense(userId, expenseNo);
	}
	public List<ExpenseData> filterExpenses(int userId, String category, String date, String min, String max)
	        throws SQLException {
	    return userdao.filterExpenses(userId, category, date, min, max);
	}
	
	public boolean updateMonthlyLimit(int userId, int newLimit) throws SQLException {
	    return userdao.updateMonthlyLimit(userId, newLimit);
	}

	
	}

