package com.oops;

import java.util.Scanner;

public class CreditCardPayment implements Payment{
	Scanner sc= new Scanner(System.in);
	public void displayMessage() {
	
		System.out.println("Welcome to credit card payment");		
	}
	
	public void creditPayment() {
		System.out.println("The credit payment was sucessfully done");
	}
	
	public void creditCardDetails(String credit){
		System.out.println("Enter your credit card number");
		String s2=sc.next();
		System.out.println("Enter how much amoount you want to transact");
		int n = sc.nextInt();
		System.out.println("Enter your password");
		String s3=sc.next();
		if(credit.equals(s2)) {
			creditPayment();
		}
	}

}
