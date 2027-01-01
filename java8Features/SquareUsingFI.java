package com.java8Features;

import java.util.Scanner;
import java.util.function.Function;

public class SquareUsingFI {

	public static void main(String[] args) {
		
		//2.Using Function interface, find the square of a given integer value.
		
//		int x=10;
//		Function<Integer,Integer>square= sq->sq*sq;
//		System.out.println("square of the"+" "+ x+" " +"is :"+square.apply(x));
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num=16;
		Function<Integer,Integer>cube= n->n*n*n;
		System.out.println("Cube of the given number is:"+cube.apply(num));
		
	}

}
