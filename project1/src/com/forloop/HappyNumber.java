package com.forloop;

import java.util.Scanner;

public class HappyNumber {
//16 ->1^2+6^2 = 1+36 =37 
	// 1 and 4 ... edge cases
	
	static void isHappy(int n) {
		int r = 0;
		while(n!=1 && n!=4) {
			int sum =0;
			while(n>0) {
				r = n%10; //16 ->6
				int sqr = r*r;
				sum = sum+sqr;
				n = n/10;	
			}n=sum;
		}if(n==1) {
			System.out.println("The given number is a happy number");
		}else {
			System.out.println("The given num is not a happy number");
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		isHappy(n);

	}

}
