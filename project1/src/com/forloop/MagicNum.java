package com.forloop;

import java.util.Scanner;

public class MagicNum {
	//Find the largest digit in a given number.	
	static void sumOdd(int n) {
		//1234
		int largedigit =0;
		while(n>0) {
			int r =n%10;//-->4
			if(r>largedigit) {
				largedigit++;
				}
		}System.out.println("largest NUm:"+largedigit);
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a num");
		int n = sc.nextInt();
		sumOdd(n);
	}

}
