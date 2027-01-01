package com.java8Features;

import java.util.function.Predicate;

public class EvenOdd {

	public static void main(String[] args) {
		
//		Predicate<Integer>p=new Predicate<Integer>() {
//			public boolean test(Integer m) {
//				return m%2==0;
//			}
//		};
//		
//		System.out.println(p.test(10));
//		System.out.println(p.test(7));
//			
		
		
		//IMP METHODS OF PREDICATE
		
//		test();Checks a condition
//		and();	Combines two conditions using AND
//		or();	Combines two conditions using OR
//		negate();	Reverses the result
//		isEqual(); Creates a predicate to check equality
		
		Predicate<Integer>p=n->n%2==0;
		System.out.println(p.test(1000));
		System.out.println(p.test(1345));
		}

}
