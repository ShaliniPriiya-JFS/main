package com.java8Features;

import java.util.function.Consumer;

public class Consumer1 {

	public static void main(String[] args) {
		Consumer<Integer>c =n -> {
			System.out.println(n);
		};
		c.accept(10);
		
		
		Consumer<String>s=n->{
			System.out.println(n);
		};
		s.accept("shalini");
		
		
		}

}
