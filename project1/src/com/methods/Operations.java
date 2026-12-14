package com.methods;

import java.util.Scanner;

public class Operations {

	static int add(int a, int b) {
		int sum = a + b;
		sub(sum, b);
		// System.out.println("sum of two numbers is:"+sum);
		return sum;
	}

	static int sub(int sum, int c) {
		int sub = sum - c;
		System.out.println("sub of two numbers is:" + sub);

		return sub;
	}

	int mul(int sub, int d) {
		int mul = sub * d;
		System.out.println("mul of two numbers is:" + mul);
		div(mul, d);
		return mul;
	}

	int div(int mul, int e) {
		int div = mul / e;
		System.out.println("div" + " of two numbers is:" + div);
		add(div, e);
		return div;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a val:");
		int a = sc.nextInt();
		System.out.println("enter b val:");
		int b = sc.nextInt();
		System.out.println("enter c value:");
		int c = sc.nextInt();
		System.out.println("enter d value:");
		int d = sc.nextInt();
		System.out.println("enter e val:");
		int e = sc.nextInt();
		Operations p1 = new Operations();

		System.out.println("sum of two numbers is:" + p1.mul(a, b));

	}

}
