package com.forloop;
import java.util.Scanner;

public class Forloop {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int num = sc.nextInt();
		for(int i=0;i<=num;i++) {

			num = num%10;
		}

		System.out.println(num);

		
	}

}
