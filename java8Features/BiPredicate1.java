package com.java8Features;

import java.util.function.BiPredicate;

public class BiPredicate1 {

	public static void main(String[] args) {
		
		BiPredicate<Integer,Integer>p = (a,b) -> a>b;
		System.out.println(p.test(20, 10));
		System.out.println(p.test(100, 10));
		System.out.println(p.test(20, 50));
	}

}
