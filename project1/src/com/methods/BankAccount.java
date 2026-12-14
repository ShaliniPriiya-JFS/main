package com.methods;
import java.util.Scanner;

public class BankAccount {
	String accountNumber;
	String customerName;
	double  balance;
	
	double deposit(double depositAmount) {
		balance = balance +  depositAmount;
		return balance;
	}
	double withdraw(double withdrawl) {
		balance = balance - withdrawl;
		return balance;
	}
	void transfer( BankAccount anotherBankAcc,double amount ) {
		balance = balance - amount;
		anotherBankAcc.balance = anotherBankAcc.balance+amount;
	}
	double calcInterest(double rate) {
		double interest = balance*rate/100;
		return interest;
	}
	
	public static void main(String[] args) {
		System.out.println("***********************WELCOME TO THE BANK ACC APPLICATON***********************");
		System.out.println("________________________________________________________________________________");
		System.out.println("                                                                               ");

		//first acc 
		Scanner sc = new Scanner(System.in);
		BankAccount b1 = new BankAccount();
		System.out.print("Enter the first account number:");
		b1.accountNumber=sc.nextLine();
		System.out.print("enter the name of the first customer:");
		b1.customerName = sc.nextLine();
		System.out.print("Enter the balance amunt for the first person:");
		b1.balance=sc.nextDouble();
		sc.nextLine();
		System.out.println("*******************************************************************************");

		
		// sec acc
		BankAccount b2 = new BankAccount();
		System.out.print("Enter the second account number:");
		b2.accountNumber=sc.nextLine();

		System.out.print("enter the name of the second customer:");
		b2.customerName = sc.nextLine();
		System.out.print("Enter the balance amunt for the second person:");
		b2.balance=sc.nextDouble();
		System.out.println("*******************************************************************************");
		
		//deposit
		System.out.print("enter the amount to be deposited:");
		double depositAmount = sc.nextDouble();
		System.out.println("the remaining balance is: "+b1.deposit(depositAmount));
		System.out.println("*******************************************************************************");

		
		//withdraw
		sc.nextLine();
		System.out.print("enter the amount to be withdraw:");
		double withdrawl=sc.nextDouble();
		System.out.println("the remaining bal after withdrawl amount is:"+b1.withdraw(withdrawl));
		System.out.println("*******************************************************************************");

		
		//transfer
		sc.nextLine();
		System.out.print("enter the amount that is going to transfer from acc1 to acc2:");
		double amount = sc.nextDouble();
		b1.transfer(b2,amount);
		System.out.print("first acc bal after transfer:"+b1.balance);
		System.out.println("second acc bal after transfer:"+b2.balance);
		System.out.println("*******************************************************************************");


		//cal Interest
		sc.nextLine();
		System.out.print("enter the rate :");
		double rate = sc.nextDouble();
		System.out.println("The calculated inetrest is:"+b1.calcInterest(rate));
		System.out.println("*******************************************************************************");
		
	}

}
