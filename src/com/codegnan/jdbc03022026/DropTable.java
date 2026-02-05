package com.codegnan.jdbc03022026;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DropTable {
static final String jdbccurl="jdbc:mysql://localhost:3306/jfs46";
static final String username = "root";
static final String password = "Root";
   public static void main(String[] args) {
	   try(Connection connection = DriverManager.getConnection(jdbccurl, username, password);
Statement statement = connection.createStatement()) {
		   String sqlQuery="drop table employee";
		   statement.executeUpdate(sqlQuery);
		   System.out.println("Table Deleted successfully");
	   }catch(SQLException e) {
		   e.printStackTrace();
	   }
   }
}
