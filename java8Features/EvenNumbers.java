package com.java8Features;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class EvenNumbers {

	public static void main(String[] args) {
//		1.Using Predicate Interface find the even numbers in a given list 		
//		List <Integer> l=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
//		Predicate <Integer> even =e -> e%2 == 0;
//		
//		for(int num: l) {
//			if(even.test(num)) {
//				System.out.println(num);
//			}
//		}
		
		List<Integer>l=Arrays.asList(2,4,5,8,19,13456,9978);
		Predicate<Integer>even= e->e%2==0;
		for(int num:l) {
			if(even.test(num)) {
				System.out.println(num);
			}
		}
		
	}

}
