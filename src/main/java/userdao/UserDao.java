package userdao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import usermodel.User;
import usermodel.ExpenseData;
import userutil.UserUtil;

public class UserDao {

    private static final String ADMIN_SQL = "SELECT * FROM admin WHERE email=? AND password=?";
    private static final String USER_SQL = "SELECT * FROM users WHERE email=? AND password=?";
    private static final String INSERT_USER_SQL = "INSERT INTO users (name, email, expenselimit, password) VALUES (?, ?, ?, ?)";
    private static final String SHOW_EXPENSES = "SELECT * FROM expenses WHERE user_id=?  ORDER BY date ASC;";
    private static final String SELECT_EXPENSE_LIMIT = "SELECT expenselimit FROM users WHERE id=?";
    private static final String TOTAL_EXPENSE = "SELECT IFNULL(SUM(amount), 0) AS total FROM expenses WHERE user_id = ? AND MONTH(date) = MONTH(CURDATE()) AND YEAR(date) = YEAR(CURDATE())";
   
    // ✅ Validate Admin
    public boolean validateAdmin(User adminUser) {
        try (Connection con = UserUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(ADMIN_SQL)) {

            ps.setString(1, adminUser.getEmail());
            ps.setString(2, adminUser.getPassword());
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ✅ Validate User
    public User validateUser(String email, String password) throws SQLException {
        try (Connection con = UserUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(USER_SQL)) {

            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int expenseLimit=rs.getInt("expenseLimit");
                return new User(id, name, email,expenseLimit, password);
            }
            return null;
        }
    }

    // ✅ Register new user
    public boolean insertUser(User signupUser) {
        try (Connection con = UserUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_USER_SQL)) {

            ps.setString(1, signupUser.getName());
            ps.setString(2, signupUser.getEmail());
            ps.setInt(3, signupUser.getExpenseLimit());
            ps.setString(4, signupUser.getPassword());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ✅ Add Expense
    public boolean addExpense(ExpenseData expense) throws SQLException {
        String sqlNextNo = "SELECT IFNULL(MAX(expense_no), 0) + 1 AS next_no FROM expenses WHERE user_id = ?";
        String insertSql = "INSERT INTO expenses (user_id, expense_no, category, amount, date, note) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = UserUtil.getConnection()) {
            int nextNo = 1;

            // Step 1: Get next expense_no
            try (PreparedStatement ps1 = con.prepareStatement(sqlNextNo)) {
                ps1.setInt(1, expense.getUserId());
                ResultSet rs = ps1.executeQuery();
                if (rs.next()) nextNo = rs.getInt("next_no");
            }

            // Step 2: Insert expense
            try (PreparedStatement ps2 = con.prepareStatement(insertSql)) {
                ps2.setInt(1, expense.getUserId());
                ps2.setInt(2, nextNo);
                ps2.setString(3, expense.getCategory());
                ps2.setDouble(4, expense.getAmount());
                ps2.setString(5, expense.getDate());
                ps2.setString(6, expense.getNote());
                return ps2.executeUpdate() > 0;
            }
        }
 
    }

    // ✅ Fetch Monthly Limit
    public double getMonthlyLimit(int userId) throws SQLException {
        double limit = 0;
        try (Connection con = UserUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_EXPENSE_LIMIT)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                limit = rs.getDouble("expenselimit");
            } else {
                limit = 0;
            }
        }
        return limit;
    }

    // ✅ Fetch Total Spent in Current Month
    public double getTotalSpent(int userId) throws SQLException {
        double total = 0;
        try (Connection con = UserUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(TOTAL_EXPENSE)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) total = rs.getDouble("total");
        }
        return total;
    }

    // ✅ Fetch All Expenses
    public List<ExpenseData> getAllExpenses(int userId) throws SQLException {
        List<ExpenseData> list = new ArrayList<>();

        try (Connection con = UserUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(SHOW_EXPENSES)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
            	list.add(new ExpenseData(
            		    rs.getInt("user_id"),
            		    rs.getString("category"),
            		    rs.getDouble("amount"),
            		    rs.getString("date"),
            		    rs.getString("note"),
            		    rs.getInt("expense_no")
            	
                ));
            }
        }
        return list;
    }
   
    
    public ExpenseData getExpenseById(int userId, int expenseNo) throws SQLException {
        String sql = "SELECT * FROM expenses WHERE user_id=? AND expense_no=?";
        try (Connection con = UserUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, expenseNo);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
            	return new ExpenseData(
            		    rs.getInt("user_id"),
            		    rs.getString("category"),
            		    rs.getDouble("amount"),
            		    rs.getString("date"),
            		    rs.getString("note"),
            		    rs.getInt("expense_no")
            		);

            }
        }
        return null;
    }
    
    public boolean updateExpense(ExpenseData e) throws SQLException {
        String sql = "UPDATE expenses SET category=?, amount=?, date=?, note=? WHERE user_id=? AND expense_no=?";

        try (Connection con = UserUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getCategory());
            ps.setDouble(2, e.getAmount());
            ps.setString(3, e.getDate());
            ps.setString(4, e.getNote());
            ps.setInt(5, e.getUserId());
            ps.setInt(6, e.getExpenseNo());

            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean deleteExpense(int userId, int expenseNo) throws SQLException {
        String sql = "DELETE FROM expenses WHERE user_id = ? AND expense_no = ?";

        try (Connection con = UserUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, expenseNo);

            return ps.executeUpdate() > 0;
        }
    }
    public List<ExpenseData> filterExpenses(int userId, String category, String date, String min, String max)
            throws SQLException {

        StringBuilder sql = new StringBuilder("SELECT * FROM expenses WHERE user_id = ?");
        List<Object> params = new ArrayList<>();
        params.add(userId);

        if(category != null && !category.isEmpty()) {
            sql.append(" AND category LIKE ?");
            params.add("%" + category + "%");
        }

        if(date != null && !date.isEmpty()) {
            sql.append(" AND date = ?");
            params.add(date);
        }

        if(min != null && !min.isEmpty()) {
            sql.append(" AND amount >= ?");
            params.add(Double.parseDouble(min));
        }

        if(max != null && !max.isEmpty()) {
            sql.append(" AND amount <= ?");
            params.add(Double.parseDouble(max));
        }

        Connection con = UserUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(sql.toString());

        for(int i = 0; i < params.size(); i++) {
            ps.setObject(i + 1, params.get(i));
        }

        ResultSet rs = ps.executeQuery();
        List<ExpenseData> list = new ArrayList<>();

        while(rs.next()) {
            list.add(new ExpenseData(
                rs.getInt("user_id"),
                rs.getString("category"),
                rs.getDouble("amount"),
                rs.getString("date"),
                rs.getString("note"),
                rs.getInt("expense_no")
            ));
        }

        return list;
    }
    
    public boolean updateMonthlyLimit(int userId, int newLimit) throws SQLException {
        Connection con = UserUtil.getConnection();
        PreparedStatement ps = con.prepareStatement("UPDATE users SET expenselimit=? WHERE id=?");
        ps.setInt(1, newLimit);
        ps.setInt(2, userId);

        return ps.executeUpdate() > 0;
    }




}

