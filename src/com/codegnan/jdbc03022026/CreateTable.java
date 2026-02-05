package com.codegnan.jdbc03022026;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable {
	static final String driverName= "com.mysql.cj.jdbc.Driver";
	static final String url = "jdbc:mysql://localhost:3306/jfs46";
	static final String username = "root";
	static final String password = "Root";
	
	public static void main(String[] args) {
		Connection conn = null;
		Statement stmt = null;
		
		try {
			Class.forName(driverName);
			conn = DriverManager.getConnection(url, username, password);
			stmt = conn.createStatement();
			String sqlQuery = "CREATE TABLE IF NOT EXISTS EMPLOYEE(" 
			+ "ENO INT AUTO_INCREMENT PRIMARY KEY,"
			+ "ENAME VARCHAR(100),"
			+ "ESAL DECIMAL(10,2)," 
			+ "EADDR VARCHAR(100)" + ")";
			stmt.execute(sqlQuery);
			System.out.println("TABLE CREATED SUCCESSFULLY");
			}
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		}catch (SQLException e) {
			e.printStackTrace();
		}
		finally {
			if(stmt!=null) {
				try {
					stmt.close();
				}
				catch(SQLException e) {
				e.printStackTrace();	
				}
				if(conn!=null) {
					try {
						conn.close();
					}catch(SQLException e) {
						e.printStackTrace();
					}
				}
			}
		}
	}

}
