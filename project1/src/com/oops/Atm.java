package com.oops;

import java.util.Scanner;

public class Atm {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
	}
	
	int balance=0;
	double deposit(double amount) {
		balance+=amount;
		System.out.println("The ");
		return balance;
	}
	
	double withdraw(double withdraw) {
		if(withdraw<=balance) {
		balance-=withdraw;
		}
		return balance;
	}
	
	void checkBalance() {
		System.out.println();
	}

}
