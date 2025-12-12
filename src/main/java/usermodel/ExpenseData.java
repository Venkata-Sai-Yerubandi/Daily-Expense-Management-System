package usermodel;

public class ExpenseData {
 
	   private int id;              // unique expense ID
	    private int userId;          // foreign key from users table
	    private String category;     // category (Food, Travel, etc.)
	    private double amount;       // expense amount
	    private String date;         // date of expense
	    public int getExpenseNo() {
			return expense_no;
		}

		public ExpenseData( int userId, String category, double amount, String date, String note,
				int expense_no) {
			
			
			this.userId = userId;
			this.category = category;
			this.amount = amount;
			this.date = date;
			this.note = note;
			this.expense_no = expense_no;
		}

		public void setExpense_no(int expense_no) {
			this.expense_no = expense_no;
		}

		private String note; 
	    private int expense_no;// optional note or description

	    // 🔹 Default constructor
	    public ExpenseData() {
	    }

	    // 🔹 Parameterized constructor (useful for inserts)
	    public ExpenseData(int userId, String category, double amount, String date, String note) {
	        this.userId = userId;
	        this.category = category;
	        this.amount = amount;
	        this.date = date;
	        this.note = note;
	    }

	    // 🔹 Full constructor (for complete record)
	    public ExpenseData(int id, int userId, String category, double amount, String date, String note) {
	        this.id = id;
	        this.userId = userId;
	        this.category = category;
	        this.amount = amount;
	        this.date = date;
	        this.note = note;
	    }

	    // 🔹 Getters and Setters
	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public int getUserId() {
	        return userId;
	    }

	    public void setUserId(int userId) {
	        this.userId = userId;
	    }

	    public String getCategory() {
	        return category;
	    }

	    public void setCategory(String category) {
	        this.category = category;
	    }

	    public double getAmount() {
	        return amount;
	    }

	    public void setAmount(double amount) {
	        this.amount = amount;
	    }

	    public String getDate() {
	        return date;
	    }

	    public void setDate(String date) {
	        this.date = date;
	    }

	    public String getNote() {
	        return note;
	    }

	    public void setNote(String note) {
	        this.note = note;
	    }

	    @Override
	    public String toString() {
	        return "Expense [id=" + id + ", userId=" + userId + ", category=" + category +
	                ", amount=" + amount + ", date=" + date + ", note=" + note + "]";
	    }

	
}
