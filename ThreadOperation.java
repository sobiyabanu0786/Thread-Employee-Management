package thread_project;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ThreadOperation extends Thread {
	
	int choice;
	int id;
	String name;
	String department;
	int salary;
	
	ThreadOperation(int choice, int id, String name, String department, int salary){
		this.choice = choice;
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
	}
	public void run() {
		try {
			Connection con = DatabaseConnection.getConnection();
			 
			switch (choice) {
			case 1:
				PreparedStatement insert = con.prepareStatement("INSERT INTO employees(name, department, salary) Values(?,?,?)");
				insert.setString(1, name);
				insert.setString(2, department);
				insert.setInt(3,  salary);				
				insert.executeUpdate();
				System.out.println("Employee Created");
				break;
				
			case 2:
				PreparedStatement select = con.prepareStatement("SELECT * FROM employees");
				ResultSet rs = select.executeQuery();
				while(rs.next()) {
					System.out.println(rs.getInt("id") + " " +
				                       rs.getString("name") + " " +
							           rs.getString("department") + " " +
				                       rs.getInt("salary"));
				}
				break;
					
			case 3:
				PreparedStatement update = con.prepareStatement("UPDATE employees SET salary=? WHERE id=?");
				update.setInt(1,  salary);
				update.setInt(2,  id);
				update.executeUpdate();
				System.out.println("Employee Updated");
				break;
	
			case 4:
				PreparedStatement delete = con.prepareStatement("DELETE FROM employees WHERE id=?");
				delete.setInt(1,  id);
				delete.executeUpdate();
				System.out.println("Employee Deleted");
				break;
				
			default:
					System.out.println("Invalid Choice");
						
				}
				con.close();
					
				}catch(Exception e) {
					System.out.println(e);
			}
		}
	}

