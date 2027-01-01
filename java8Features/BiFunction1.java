package com.java8Features;

import java.util.function.BiFunction;

public class BiFunction1 {
	public static void main(String[]args) {
		BiFunction<Integer,Integer,Integer>g=(a,b)->a+b;
		System.out.println(g.apply(10,20));
		
		BiFunction<String,String,String>s=(c,d)->c+d;
		System.out.println(s.apply("Shalini", "Priya"));
		
		BiFunction<Integer,Float,Float>f=(e,f1)->e+f1;
		System.out.println(f.apply(10,(float) 10.0));
		
		
		
		
	}

}
