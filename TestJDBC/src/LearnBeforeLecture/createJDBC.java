package LearnBeforeLecture;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class createJDBC {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student1","root","12345");
		
		Statement stmt = con.createStatement();
		
		ResultSet rs = stmt.executeQuery("Select * from employees");
		
		
		while(rs.next()) {
			
			int id = rs.getInt("id");
			String name = rs.getString("name");
			String job_title = rs.getString("job_title");
			double salary = rs.getDouble("salary");
			
			
			System.out.println("id : "+id);
			System.out.println("name : "+name);
			System.out.println("job title : "+job_title);
			System.out.println("salary : "+salary);
			
		}
		
	}
}
