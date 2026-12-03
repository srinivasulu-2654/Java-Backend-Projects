package com.jdbc.practice;

public class DBDetails {
	
	public static final String url = "jdbc:mysql://localhost:3306/5th_jan_2026_batch";
	public static final String username = "root";
	public static final String password = "Root@123";
	public static final String query = "select * from bankverification where id=?";
	
	
	public static final String query1 = "select * from bankverification where id in(?,?,?)";
	
	public static final String query3 = "update bankverification set name=? where id=?";
}	
