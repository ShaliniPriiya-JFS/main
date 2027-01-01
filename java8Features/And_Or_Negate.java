package com.java8Features;

import java.util.function.Predicate;

public class And_Or_Negate {

	public static void main(String[] args) {
		Predicate<Integer>p1=n->n>10;
		Predicate<Integer>p2=n1->n1<10;
//		System.out.println(p1.and(p2).test(25));
//		System.out.println(p1.or(p2).test(25));
//		System.out.println(p1.or(p2).and(p2).test(9));
//		System.out.println(p1.and(p2).and(p2).test(10));
//		System.out.println(p1.and(p2).or(p1).test(10));
//		
//		System.out.println(p1.negate().test(25));
		
		System.out.println(p1.and(p2).test(5));
		
	}

}
