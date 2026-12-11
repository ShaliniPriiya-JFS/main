package com.forloop;
//2. Write a Java Program to check the given number is 
//AutoMorphic
// 5 = 5*5=25
//25=625
import java.util.Scanner;
public class AutomorphicNum {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int n = sc.nextInt();
		
		int sqr=n*n;//25
		int count =0;
		int temp=n;
		
		while(temp>0) {
			count++;
		}
		int rem =sqr/10;//5
		int div = rem*10;//50
		
		if(n==rem) {
			System.out.println("The given num is a automorphic number");
		}
		else {
			System.out.println("The given num is not a automorphic num");
		}
		
	}		

	
}
