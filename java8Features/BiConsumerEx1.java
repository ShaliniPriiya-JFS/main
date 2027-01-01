package com.java8Features;

import java.util.function.BiConsumer;

public class BiConsumerEx1 {

	public static void main(String[] args) {
		
		//1.Using BiConsumer interface, 
		//print the product of two given integer values.
		
		BiConsumer <Integer,Integer> b = (n,n1)->{
			System.out.println("The product of two integers is:"+(n*n1));
		};
		b.accept(10,20);
	}

}
