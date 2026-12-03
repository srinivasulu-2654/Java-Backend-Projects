package com.dbbc.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Driver {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException 
	{
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		String url = "jdbc:mysql://localhost:3306/5th_jan_2026_batch";
		String username = "root";
		String password = "Root@123";
		
		Connection con =  DriverManager.getConnection(url,username,password);
		
		Statement stmt =  con.createStatement();
		
		String updatedQuery = "update bankverification set status='cancelled' where id=2";
		
		int recordUpdated = stmt.executeUpdate(updatedQuery);
		
		ResultSet res =  stmt.executeQuery("select * from bankverification");
		
		while(res.next())
		{
			int id = res.getInt(1);
			String name = res.getString(2);
			String branch = res.getString(3);
			String status = res.getString(4);
			
			System.out.println("id: " + id + " name: " + name + " branch : " + branch + " status: " + status);
			
			
		}
	}
}
