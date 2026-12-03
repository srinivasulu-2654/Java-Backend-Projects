package com.kodewala;

class Delivery1 {
	String name;
	String address1;
	String address2;
	String city;
	String pincode;
	public Delivery1(String name, String address1, String address2, String city, String pincode) {
		super();
		this.name = name;
		this.address1 = address1;
		this.address2 = address2;
		this.city = city;
		this.pincode = pincode;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress1() {
		return address1;
	}
	public void setAddress1(String address1) {
		this.address1 = address1;
	}
	public String getAddress2() {
		return address2;
	}
	public void setAddress2(String address2) {
		this.address2 = address2;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	
	
}

class Order1{
	
	String status;
	String message;
	public Order1(String status, String message) {
		super();
		this.status = status;
		this.message = message;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	
}

public class Driver1 {

	public static void main(String[] args) {
		
		Delivery1 delivery = new Delivery1("Sreenu", "Gandhi park", "Kurkunda Road", "Bengaluru", null);
		Order1 order;
		
		System.out.println("Driver1.main()......START");
		
		try {
			String pincode = delivery.getPincode();
			System.out.println(pincode.charAt(0)); // NPE
			order = new Order1("Placed", "Sent for delivery");
		} catch (NullPointerException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			order = new Order1("Hold", "Incomplete address");
		}
		
		System.out.println(order.getStatus());
		
		System.out.println("Driver1.main()......END");
	}

}
