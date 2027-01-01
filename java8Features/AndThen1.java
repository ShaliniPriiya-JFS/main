package com.java8Features;

import java.util.function.Function;

public class AndThen1 {

	
	//andThen is used to execute two functions one after another
	public static void main(String[] args) {
		
		Function<Integer,Integer> f1 = n->n*n;
		Function<Integer,Integer> f2 = n ->n/10;
		
		System.out.println(f1.andThen(f2).apply(5));
		System.out.println(f1.compose(f2).apply(10));

		
	}

}
