package com.java8Features;

import java.util.function.Supplier;

public class SupplierEx1 {

	public static void main(String[] args) {
		
//		Supplier<Integer>s=()->100;
//		System.out.println(s.get());
//		
		
		Supplier<Double>s=()->Math.random();
		System.out.println(s.get());
	}

}
