package com.java8Features;

import java.util.function.Function;

public class Functions1 {

	public static void main(String[] args) {
		
		Function<Integer,Integer>f = n->n*10;
		System.out.println(f.apply(5));
		System.out.println(f.apply(10));
		
		Function<Integer,Integer>f1=n1 ->n1*10;
		System.out.println(f.apply(10));
		System.out.println(f.apply(200));
		
		Function<Integer,Integer>f2=n1 ->n1*n1;
		System.out.println(f2.apply(5));
		System.out.println(f2.apply(10));

		
		
	}

}
