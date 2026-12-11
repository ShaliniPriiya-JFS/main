package com.forloop;

import java.util.Scanner;

public class Max_factor {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int n = sc.nextInt();
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				System.out.println("the factors:"+i);
			}
		}System.out.println("the maximum number:"+n/2);

	}

}
