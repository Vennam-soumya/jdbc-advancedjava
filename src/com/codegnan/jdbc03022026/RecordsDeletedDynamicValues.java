package com.codegnan.jdbc03022026;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class RecordsDeletedDynamicValues {

	static final String jdbccurl="jdbc:mysql://localhost:3306/jfs46";
	static final String username = "root";
	static final String password = "Root";

	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection(jdbccurl, username, password);
				Statement statement = connection.createStatement()) {
			Scanner scanner=new Scanner(System.in);
			
			 System.out.println("Enter Employee Number");
				int number = scanner.nextInt();
				System.out.println("Enter Employee Name :");
				String name = scanner.next();
				System.out.println("Enter Employee Salary :");
				double salary = scanner.nextDouble();
				System.out.println("Enter Employee Address");
				String address = scanner.next();
				
				String sqlQuery = "delete from employee where eno=" + number;
				
			//String sqlQuery = "delete from employee where eaddr='" + address + "', ename='" + name + "', esal=" + salary + "eno=" + number;
				
							//String sqlQuery = "delete from employee where eaddr='...' , ename='...' , esal=... where eno=...";
							int rowsAffected=statement.executeUpdate(sqlQuery);
							if(rowsAffected==1) {
								System.out.println(rowsAffected+" record deleted successfully");
							}else {
								System.out.println("Record deleted failure");
							}
							
							}catch (SQLException e) {
								e.printStackTrace();
							}
							
						}


						}
