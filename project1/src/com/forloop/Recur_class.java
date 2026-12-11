package com.forloop;

import java.util.Scanner;

public class Recur_class {
	////Q) WAP to print Factorial of given number using Recursion ..? 
	static int recurFact(int n) {
		if(n==0||n==1) {
			return 1;
			}
			
		return n*recurFact((n-1));
	}

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		int n1=recurFact( n);
		System.out.println(n1);

	}

}
