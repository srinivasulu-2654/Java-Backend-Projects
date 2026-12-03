package com.jdbc.practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBCPrepStmt {
	
	public void doOperations() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con =  DriverManager.getConnection(DBDetails.url,DBDetails.username,DBDetails.password);
		
		PreparedStatement prepStmt =  con.prepareStatement(DBDetails.query3);
		
		prepStmt.setString(1, "lakshman");
		prepStmt.setInt(2, 3);
		
		int updatedRecord = prepStmt.executeUpdate();
		
		System.out.println("Updated Records are : " + updatedRecord);
		
		PreparedStatement prepStmt1 = con.prepareStatement("select * from bankverification where id=3");
		
		ResultSet res =  prepStmt1.executeQuery();
		
		while(res.next())
		{
			int id = res.getInt(1);
			String name = res.getString(2);
			String branch = res.getString(3);
			String status = res.getString(4);
			
			System.out.println("id: " + id + " name: " + name + " branch: " + branch + " status: " + status);
		}
	}
}
