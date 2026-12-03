package com.learn;

import java.sql.*;

public class Main {
	public static void main(String[] args) throws ClassNotFoundException {

		String url = "jdbc:mysql://localhost:3306/student1";
		String username = "root";
		String password = "12345";

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

		} catch (ClassNotFoundException e) {
			System.out.println(e.getMessage());
		}

		try {

			Connection con = DriverManager.getConnection(url, username, password);

			Statement stmt = con.createStatement();

			ResultSet rs = stmt.executeQuery("Select * from employees");

			while (rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String job_title = rs.getString("job_title");
				double salary = rs.getDouble("salary");

				System.out.println();
				System.out.println("==============");

				System.out.println("id :" + id);
				System.out.println("name : " + name);
				System.out.println("job_title : " + job_title);
				System.out.println("salary : " + salary);
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

	}
}
