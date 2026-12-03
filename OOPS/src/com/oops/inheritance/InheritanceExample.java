package com.oops.inheritance;

class BankingAccount {
	
	double balance;
	
	public BankingAccount(double balance) {
		this.balance = balance;
	}
	
	public void showBalance() {
		System.out.println("Account balance is: " + balance);
	}
}

class SavingsAccount extends BankingAccount {
	
	double interestRate;
	
	public SavingsAccount(double balance,double interestRate) {
		super(balance);
		this.interestRate = interestRate;
	}
	
	public void calculateInterestRate() {
		double interest = balance * interestRate / 100;
		System.out.println(interest);
	}
}

public class InheritanceExample {
	public static void main(String[] args)
	{
		SavingsAccount acct = new SavingsAccount(204300, 5);
		acct.showBalance();
		acct.calculateInterestRate();
	}
}
