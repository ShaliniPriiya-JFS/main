package com.java8Features;

import java.util.function.Predicate;

public class PredicateWithString {

	public static void main(String[] args) {
		Predicate<String>r=name->name.startsWith("A");
		System.out.println(r.test("Anil"));
		System.out.println(r.test("sruthi"));
	}

}
