package LearnBeforeLecture;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertData {

	public static void main(String[] args) {

		String url = "jdbc:mysql://localhost:3306/student1";
		String username = "root";
		String password = "12345";

		String query = "insert into employees (id, name, job_title, salary) values(3,'harshit','devOps Engineer', 87000);";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {

			e.printStackTrace();
		}

		try {
			Connection con = DriverManager.getConnection(url, username, password);

			Statement stmt = con.createStatement();

			int rowsAffected = stmt.executeUpdate(query);

			if (rowsAffected > 0) {
				System.out.println("Insert Successfull. " + rowsAffected + " row(s) affected");
			} else {
				System.out.println("Insertion Failed ");
			}

			stmt.close();
			con.close();
			System.out.println("completion closes successfully ");

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
