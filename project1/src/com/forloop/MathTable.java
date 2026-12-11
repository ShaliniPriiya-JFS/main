package com.forloop;

import java.util.Scanner;

public class MathTable {
	static void table(int n1,int n2) {
		for(int i=1;i<=n2;i++) {
			System.out.println(n1+"X"+i+"="+(n1*i));
		}
	
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int n1 = sc.nextInt();
		System.out.println("enter a num where you want to stop");
		int n2=sc.nextInt();
		
		table(n1,n2);

	}

}


