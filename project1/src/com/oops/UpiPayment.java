package com.oops;

import java.util.Scanner;

public class UpiPayment implements Payment {
	Scanner sc = new Scanner(System.in);
	
	public void displayMessage() {
		System.out.println("Welcome to Upi payment");		
	}
	
	public void UpiPayment() {
		System.out.println("the upi payment is succesfully done");
	}
	
	public void upiDetails(String upi) {
		System.out.println("Enter your UPI number or ID");
		String s = sc.next();
		System.out.println("Enter how much amount you want to transact");
		int n = sc.nextInt();
		System.out.println("Enter the password ");
		String s1 = sc.next();
		if(upi.equals(s)) {
			UpiPayment();
		}
	}

}
