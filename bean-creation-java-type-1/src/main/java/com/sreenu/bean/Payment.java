package com.sreenu.bean;

public class Payment {
	
	private String refId;
	private String status;
	public String getRefId() {
		return refId;
	}
	public void setRefId(String refId) {
		this.refId = refId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	public void doPayment()
	{
		System.out.println("Payment.doPayment.... RefId is: " + refId + " status: " + status);
	}
}
