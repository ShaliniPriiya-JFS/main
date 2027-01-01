package com.java8Features.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class NumbersGreayerThan20 {

	public static void main(String[] args) {
		
		List<Integer>l=Arrays.asList(10,20,40,50,22);
		List<Integer>l1=l.stream().filter(a->a>20).collect(Collectors.toList());
		System.out.println(l1);
	}

}
