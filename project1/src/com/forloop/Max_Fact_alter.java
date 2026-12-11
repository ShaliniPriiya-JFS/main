package com.forloop;

import java.util.Scanner;

public class Max_Fact_alter {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int n = sc.nextInt();

		int max_num = 0;

		for (int i = 1; i <n; i++) {
			if (n % i == 0) {
				if (i > max_num) {
					max_num = i;
				}
			}

		}
		System.out.println("max number:" + max_num);
	}
}
