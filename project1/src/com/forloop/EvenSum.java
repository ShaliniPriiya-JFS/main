package com.forloop;

import java.util.Scanner;
// .write a java program to print the sum of digits in the even position of given number 

public class EvenSum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a num:");// 1234
		int num = sc.nextInt();
		int mod = 0;
		int sum = 0;
		int count = 0;
		while (num > 0) {
			mod = num % 10;// 4
			num = num / 10;// 123
			if (count % 2 == 0) {
				sum = sum + mod;
			}
			count++;

		}
		System.out.println(sum);


	}

}
