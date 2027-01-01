package com.java8Features;

import java.util.function.BiConsumer;

public class BiCononsumerMinOf2num {

	public static void main(String[] args) {
		
		
		//min val of two numbers
//		BiConsumer<Integer,Integer>b=(a,b1)->{
//			System.out.println(a<b1?a:b1);
//		};
//		b.accept(10, 20);
		
		
		//concatenation
		
		BiConsumer<String,String>s=(a,b)->{
			System.out.println(a+b);
		};
		s.accept("shalini", "priya");
		
	}

}
