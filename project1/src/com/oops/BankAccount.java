package com.oops;

public class BankAccount {
	private String accountHolderName;
	private double balance;
//	private int age;
//	private String ifcsCode;
//	private String address;
	
	//set
	public void setaccountHolderName(String accountHolderName) {
		this.accountHolderName=accountHolderName;
	}
	//get
	public String getaccountHolderName() {
		return accountHolderName;
	}
	//set
	public void setbalance(double balance) {
		this.balance=balance;
	}
	//get
	public double getbalance() {
		return balance;
	}
	
	public static void main(String[]args) {
		BankAccount b1 = new BankAccount();
		
		b1.setaccountHolderName("Shalini");
		b1.setbalance(1000000.00);
		
		System.out.println("Account holder name:"+b1.getaccountHolderName());
		System.out.println("Balance Amount is  :"+b1.getbalance());
		
	}
	
}
