package com.forloop;

import java.util.Scanner;

public class Armstrong {
	
	static void digit(int n) {
		int temp=n;
		int r = 0;
		int sum=0;
		while(n>0) {
			r=n%10;  //153 => 3
		    sum = sum +(r*r*r);
		    n = n/10;  //15
		}if(temp==sum) {
			System.out.println("The given num is a armstrong num");
		}else {
			System.out.println("The given num is not a armstrong num");
		}
		
	}
	
// armstrong = 153 (if its a 3 digit  num ) 1^3+5^3+3^3 = 153 (armstrong )
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int n = sc.nextInt();
		digit(n);

	}

}
