package com.dbbc.practice1;

import java.sql.SQLException;

public class Driver {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException
	{
		UploadProducts1 products = new UploadProducts1();
		products.insertProducts();
	}
}
