package com.forloop;

import java.util.Scanner;

public class StrongNumber {
	static int num(int rem) {
		int fact = 1;
		for(int i=rem;i>=1;i--) {
			fact=fact*i;
		}
		return fact;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a num");
		int num = sc.nextInt();
		int temp = num;
		
		int sum =0;
		for(;num>0;num = num/10) {
			int rem = num%10;
			int facto = num(rem);
			sum = sum+ facto;
			
			}
		if(sum == temp) {
			System.out.println("strong");
			
		}
		
	}

}
