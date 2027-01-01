package com.java8Features.streamapi;

import java.util.Arrays;
import java.util.List;

public class OddNumbers {

	public static void main(String[] args) {
		
		List<Integer>l=Arrays.asList(10,14,17,22,26);
		l.stream().filter(n->n%2!=0).forEach(System.out::println);
		
	}

}
