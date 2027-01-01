package com.java8Features;

import java.util.function.Function;

public class Identity {

//	Method	    Type	         Purpose
//	apply()	  Abstract	 Accepts input and returns output
//	andThen()	Default	 Executes first Function, then second
//	compose()	Default	 Executes second Function, then first
//	identity()	Static	 Returns the same input
	public static void main(String[]args) {
		
		//whatever i/p we provided will get the same 
		Function<Integer,Integer>f=Function.identity();
		System.out.println(f.apply(10));
	}
}
