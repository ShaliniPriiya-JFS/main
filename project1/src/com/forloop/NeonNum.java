package com.forloop;

import java.util.Scanner;

public class NeonNum {

	// 9 -> 9^2 -> 81 ->8+1=9
	// n==sum

	static void isNeon(int n) {
		int sum = 0;
		int r = 0;
		int sqr = n * n;
//		System.out.println(sqr);
		while (sqr > 0) {
			r = sqr % 10;// 81 -> 1
			sum = sum + r;
			sqr = sqr / 10;
		}
		if (n == sum) {

			System.out.println("The given num is a neon number");
		} else {
			System.out.println("The given num is not a neon num");
		}

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int n = sc.nextInt();
		isNeon(n);

	}

}
