package com.java8Features;

import java.util.function.BiPredicate;

public class BiPredicate2 {

	public static void main(String[]args) {
		
		
		BiPredicate<Integer,Integer>p=(a,b) -> a>10 && b<50;
		System.out.println(p.test(11, 29));
		System.out.println(p.test(10, 22));
		
	}
}
