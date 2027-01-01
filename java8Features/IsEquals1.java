package com.java8Features;

import java.util.function.Predicate;

public class IsEquals1 {

	public static void main(String[] args) {
		
		Predicate<String>p=Predicate.isEqual("Python");
		System.out.println(p.test("Java"));
		System.out.println(p.test("Python"));
	}

}
