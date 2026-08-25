package thread_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DatabaseConnection {
	
		private static final String URL = "jdbc:mysql://localhost:3306/employees_db";
		private static final String USER = "root";
		private static final String PASS ="NewPassword123!";
		
		public static Connection getConnection() throws Exception{
			Class.forName("com.mysql.cj.jdbc.Driver");
			return DriverManager.getConnection(URL, USER, PASS);
		}
	}














