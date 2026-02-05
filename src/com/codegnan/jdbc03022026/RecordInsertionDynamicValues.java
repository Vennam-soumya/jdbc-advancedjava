package com.codegnan.jdbc03022026;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class RecordInsertionDynamicValues {
	
	static final String jdbccurl="jdbc:mysql://localhost:3306/jfs46";
	static final String username = "root";
	static final String password = "Root";
	public static void main(String[] args) {
	try(Connection connection = DriverManager.getConnection(jdbccurl, username, password);
			Statement statement = connection.createStatement()) {
		
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter number of records to insert :");
		int numberofrecords = scanner.nextInt();
		for(int i=0;i<numberofrecords;i++) {
			System.out.println("Enter Details for Records"+ (i+1));
	    System.out.println("Enter Employee Number");
		int number = scanner.nextInt();
		System.out.println("Enter Employee Name :");
		String name = scanner.next();
		System.out.println("Enter Employee Salary :");
		double salary = scanner.nextDouble();
		System.out.println("Enter Employee Address");
		String address = scanner.next();
		
		//String sqlQuery = "insert into employee values(1,'soumya',50000,'hyd')";

		//String sqlQuery = "insert into employee values("+number+",'"+name+"',"+salary+",'"+address+"')";
		
		String sqlQuery="insert into employee(eno,ename,esal,eaddr)" + "values("+number+",'"+name+"',"+salary+",'"+address+"')";
				int rowsAffected=statement.executeUpdate(sqlQuery);
		if(rowsAffected==1) {
			System.out.println(rowsAffected+" record inserted successfully");
		}else {
			System.out.println("Record inserted failure");
		}
		}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

}
