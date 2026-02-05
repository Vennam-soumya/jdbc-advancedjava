package com.codegnan.jdbc03022026;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertEmployeeTableRecords {
	
	static final String jdbccurl="jdbc:mysql://localhost:3306/jfs46";
	static final String username = "root";
	static final String password = "Root";

	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection(jdbccurl, username, password);
				Statement statement = connection.createStatement()) {
			
			//String sqlQuery = "update employee set eaddr = 'noida', "+ "ename='arun',esal=4000 where eno = 111";
			//String sqlQuery="delete from employee where eno=555";
				
				String sqlQuery="insert into employee(eno,ename,esal,eaddr)" + "values(111,'malli',60000,'hyd')";
				int rowsAffected=statement.executeUpdate(sqlQuery);
				
				if(rowsAffected==1) {
					System.out.println("Record inserted suuccessfully");
				}else {
					System.out.println("Record inserted failure");
				}
	}catch(SQLException e) {
		e.printStackTrace();
	}

	}

}
