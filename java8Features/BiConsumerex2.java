package com.java8Features;

import java.util.function.BiConsumer;

public class BiConsumerex2 {

	public static void main(String[] args) {
		//addition
//		BiConsumer<Integer,Integer>b=(a,b1)->{
//			System.out.println(a+b1);
//		};
//		b.accept(10, 20);
		
		
//		multiplication
		
//		BiConsumer<Integer,Integer>b=(a,b1)->{
//			System.out.println(a*b1);
//		};
//		b.accept(10, 2);
		
		//even numbers
		
		BiConsumer<Integer,Integer>b=(a,a1)->{
			if(a%2==0) {
				System.out.println(a);
			}if(a1==0) {
				System.out.println(a1);
			}
		};
		b.accept(10, 21);
		
	}

}
