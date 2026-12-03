package com.dbbc.practice1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.jdbc.practice.DBDetails;

public class UploadProducts1 {
	
	public void insertProducts() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection conn =  DriverManager.getConnection(DBDetails.url,DBDetails.username,DBDetails.password);
		
		PreparedStatement preparedStmt = conn.prepareStatement(DBDetailsConsts.INSERT_QUERY);
		
		long start = System.currentTimeMillis();
		
		for(int i=0;i<=7000;i++)
		{
			preparedStmt.setString(1, "iphone" + i);
			preparedStmt.setInt(2, 12000 + i);
			preparedStmt.setString(3, "Availabe");
			System.out.println("UploadProducts1.insertProducts() ...... executing " + i + " times");
			preparedStmt.addBatch();
			
			if(i % DBDetailsConsts.BATCH_SIZE == 0)
			{
				System.out.println("Executing the batch of 2000 products....");
				preparedStmt.executeBatch();
			}
		}
		
		preparedStmt.executeBatch();
		long end = System.currentTimeMillis();
		
		System.out.println("Total time taken here is : " + (end-start + " ms"));
	}
}
