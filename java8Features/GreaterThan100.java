package com.java8Features;

import java.util.function.Predicate;

public class GreaterThan100 {

	public static void main(String[] args) {
		Predicate<Integer> r =n1->n1>10;
		System.out.println(r.test(1000));
//		System.out.println(r.test(null));
//		Will throws you the NPE
		
		System.out.println(r.test(3));
	}

}
