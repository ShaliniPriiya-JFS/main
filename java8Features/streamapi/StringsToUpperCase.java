package com.java8Features.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringsToUpperCase {

	public static void main(String[] args) {
		
//		List<String>l=Arrays.asList("srikanth", "vcube", "java");
//		List<String>upperNames=l.stream().map(String::toUpperCase).collect(Collectors.toList());
//		System.out.println(upperNames);
		
		List<String>l=Arrays.asList("Srikanth","vcube","cube","priya");
		List<String> s = l.stream().map(String::toUpperCase).collect(Collectors.toList());
		System.out.println(s);
		
	}

}
