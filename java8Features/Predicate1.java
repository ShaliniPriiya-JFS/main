package com.java8Features;

import java.util.function.Predicate;

public class Predicate1 {

	public static void main(String[] args) {
		Predicate<Integer>p=new Predicate<Integer>() {
			public boolean test(Integer n) {
				
				return n%2==0;
			}
		};
		
		System.out.println(p.test(10));
		System.out.println(p.test(7));
	}

}
