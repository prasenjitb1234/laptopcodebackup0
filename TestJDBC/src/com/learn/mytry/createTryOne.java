package com.learn.mytry;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class createTryOne {
	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/student1";
		String username = "root";
		String password = "12345";
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			
			Connection con = DriverManager.getConnection(url,username,password);
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("Select * from employees");
			
			while(rs.next()) {
				
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String job_title = rs.getString("job_title");
				Double salary = rs.getDouble("salary");
				
				System.out.println("id  : "+id);
				System.out.println("name : "+name);
				System.out.println("job_title : "+job_title);
				System.out.println("salary : "+salary);
				
				
			}
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}
}
