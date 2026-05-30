package com.sakthi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class StudentApp {
	static Connection getConnection() throws Exception{
		String url="jdbc:mysql://localhost:3306/studentdb";
		String username="root";
		String password="qwertyuiop";
		Connection conn= DriverManager.getConnection(url,username,password);
		System.out.println("Database Connected!");
		return conn;
	}
	//add student
	 public static void addStudent(String name,String dept,double marks) throws Exception {
		Connection conn=getConnection();
		String sql="INSERT INTO students (name, department, marks) VALUES (?, ?, ?)";
		PreparedStatement ps=conn.prepareStatement(sql);
		ps.setString(1, name);
		ps.setString(2, dept);
		ps.setDouble(3,marks );
		ps.executeUpdate();
		System.out.println("Student Added : "+name);
		}
	 
	 public static void viewAllStudent()throws Exception{
		 Connection conn=getConnection();
		 String sql="SELECT * FROM students";
		 PreparedStatement ps=conn.prepareStatement(sql);
		 ResultSet rs =ps.executeQuery();
		 System.out.println("\n All Students:");
	      System.out.println("ID | Name | Department | Marks");
	       System.out.println("--------------------------------");
	       while (rs.next()) {
	    	   System.out.println(rs.getInt("id")+" | "+
	       rs.getString("name")+" | "+
	       rs.getString("department")+" | "+rs.getDouble("marks"));
	       }
		 
	 }
	  
	 public static void main(String[] args) throws Exception {
		 System.out.println("===== Maven Student App =====\n");
		 
		///ADD STUDENT 
		System.out.println("--- Adding Students ---");

		addStudent("SAKTHI","HR",95);
		addStudent("KUMAR","IT",89);
		addStudent("SEENU","IT",72);
		
		// View students
        System.out.println("\n--- Viewing Students ---");
        viewAllStudent();

		
	}

}


