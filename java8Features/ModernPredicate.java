package com.java8Features;

import java.util.function.Predicate;

public class ModernPredicate {

	public static void main(String[] args) {
		
		Predicate<Integer>p=n->n%2>10;
		System.out.println(p.test(10));
		System.out.println(p.test(10000));
	}

}
