package com.forloop;

public class RecursionPgm {
	// print up to 1 to 100
	static int numbers(int n) {
		if (n==100)
			return 100;
		else {
			System.out.println(n);
		}
		return numbers(n+1);
		
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		int n = 1;
		int num =numbers(n);
		System.out.println(num);
	}

}
