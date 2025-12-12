package userutil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class UserUtil {
	
	private static String URL="jdbc:mysql://localhost:3306/DAILYEXPENSEMANAGEMENTSYSTEM";
	private static String USER="root";
	private static String PASSWORD="Venkatas@i45";
	
	public static Connection getConnection()  throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		return DriverManager.getConnection(URL,USER,PASSWORD);
		
	    }
}
