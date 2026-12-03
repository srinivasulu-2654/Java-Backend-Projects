package com.constructor.constructorChaining;

class Database{
	
	String dbName,user,password;
	
	public Database() {
		this("rootdb","root","root@123");
	}
	
	public Database(String dbName,String user,String password) {
		
		this.dbName = dbName;
		this.user = user;
		this.password=password;
		connect();
	}
	
	public void connect() {
		System.out.println("Connecting with DB: " + dbName + " as " + user);
	}
}

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Database db1 = new Database();
		Database db2 = new Database("testDb","test","test@123");
	}

}
