package com.oops;

import java.util.Scanner;

public class NetBanking {

	Scanner sc= new Scanner(System.in);
	public void displayMessage() {
	
		System.out.println("Welcome to Net Banking payment");		
	}
	
	public void NetBankingPay() {
		System.out.println("The Net Banking was sucessfully done");
	}
	
	public void NetBankingDetails(String NetBanking ){
		System.out.println("Enter netBanking Mobile number");
		String s4=sc.next();
		System.out.println("Enter how much amoount you want to transact");
		int n = sc.nextInt();
		System.out.println("Enter your password");
		String s5=sc.next();
		if(NetBanking.equals(s4)) {
			NetBankingPay();
		}
	}


}
