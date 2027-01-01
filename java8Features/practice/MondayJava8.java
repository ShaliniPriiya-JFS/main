package com.java8Features.practice;

import java.util.Arrays;
import java.util.List;

public class MondayJava8 {

	public static void main(String[] args) {
//		Using BiConsumer interface, 
//		print the product of two given integer values.
		
//		BiConsumer<Integer,Integer>b1=(a,b)->{
//			System.out.println(a*b);
//		};
//		b1.accept(10, 20);

//		2.Write a Java Program using Comparator
//		find the Max element in a given list
		
		List<Integer>l=Arrays.asList(5,8,1,9,11);
		int l1=l.stream().max((a,b)->a.compareTo(b)).get();
		System.out.println(l1);
		

	}

}
