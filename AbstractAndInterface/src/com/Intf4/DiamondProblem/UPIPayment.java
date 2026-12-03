package com.Intf4.DiamondProblem;

class UPIPaymentFinal implements IPayment, IRefund{
	@Override
	public void pay() {
		// TODO Auto-generated method stub
		IPayment.super.pay(); // X	
		IRefund.super.pay(); // Y
	}
}

public class UPIPayment{

	public static void main(String[] args)
	{
		UPIPaymentFinal payment = new UPIPaymentFinal();
		payment.pay();
	}
}
