package com.forloop;

import java.util.Scanner;

public class Fact_class {
	
	static void factorial(int n) {
		int fact=1;
		for(int i=n;i>=1;i--) {
			fact = fact*i;
		}
		System.out.println("factorial:"+fact);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		factorial(n);

	}

}
