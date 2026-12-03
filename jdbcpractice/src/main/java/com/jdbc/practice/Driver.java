package com.jdbc.practice;

import java.sql.SQLException;

public class Driver {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException
	{
		JDBCPrepStmt conn = new JDBCPrepStmt();
		conn.doOperations();
	}
}
