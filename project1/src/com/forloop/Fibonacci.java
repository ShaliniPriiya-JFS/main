package com.forloop;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter which series number you want");
		int n = sc.nextInt();
		int n1 = 0;
		int n2 = 1;
		int sum = 0;
		if (n == 1) {
			System.out.println(n1);
		} else if (n == 2) {
			System.out.println(n2);
		}

		for (int count = 2; count <= n;	count++) {
			sum = n1 + n2;
			n1 = n2;
			n2 = sum;
		
			if (count == n) {
				System.out.println("The nth position is:" + sum);
				break;
			}
		}
	}

}
