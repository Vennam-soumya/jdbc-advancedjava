package com.codegnan.jdbc03022026;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateEmployeeTableRecords {
	static final String jdbccurl="jdbc:mysql://localhost:3306/jfs46";
	static final String username = "root";
	static final String password = "Root";

	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection(jdbccurl, username, password);
				Statement statement = connection.createStatement()) {
			
			String sqlQuery = "update employee set ESAL = 45000 where ENO = 1";
			int rowsAffected=statement.executeUpdate(sqlQuery);
			
			if(rowsAffected==1) {
				System.out.println("Record updated suuccessfully");
			}else {
				System.out.println("Record updated failure");
			}
}catch(SQLException e) {
	e.printStackTrace();
}

}


	
	}

