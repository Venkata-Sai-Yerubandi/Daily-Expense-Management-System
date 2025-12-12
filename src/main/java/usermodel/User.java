package usermodel;

public class User {
	private int id;
	private String name;
	private String password;
	private String email;
	private int expenseLimit;
	
	public User(String email, String password) {

		this.email = email;
		this.password = password;
	}

	public User(String name, String email,  int expenseLimit,String password) {

		this.name = name;
		this.email = email;
		this.expenseLimit=expenseLimit;
		this.password = password;
	}
	

	public User(int id, String name, String email,int expenseLimit ,String password){
		super();
		this.id = id;
		this.name = name;
		
		this.email = email;
		this.expenseLimit = expenseLimit;
		this.password = password;
		
	}

	public User(int id, String name, String password, String email) {

		this.id = id;
		this.name = name;
		this.password = password;
		this.email = email;

	}



	public int getExpenseLimit() {
		return expenseLimit;
	}

	public void setExpenseLimit(int expenseLimit) {
		this.expenseLimit = expenseLimit;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}
