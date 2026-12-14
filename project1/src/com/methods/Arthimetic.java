package com.methods;
import java.util.Scanner;

public class Arthimetic {
	int sum;
	int sub;
	int mul;
	int div;
	
	void addition(int a,int b) {
		sum = a+b;		
		System.out.println("the two numbers addition should be:"+sum);
	}
	void substraction(int a,int b) {
		sub = a-b;
		System.out.println("the two numbers substraction should be:"+sub);	
	}
	void multiply(int  a,int b) {
		mul = a*b;
		System.out.println("the two numbers multiplication should be:"+mul);
		
	}
	void division(int a,int b) {
		div = a/b;
		System.out.println("the two numbers division should be:"+div);
	}
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter a value:");
		int a = sc.nextInt();
		System.out.print("enter b value:");
		int b = sc.nextInt();
		
		Arthimetic a1 = new Arthimetic();
		 
		a1.addition(a,b);
		a1.substraction(a1.sum,10);
		a1.multiply(a1.sub,5);
		a1.division(a1.mul, 2);
	}

}
