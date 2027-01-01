package com.java8Features.streamapi;

import java.util.Arrays;
import java.util.List;

public class PrintAllEveNumbers {

	public static void main(String[] args) {
		
		List<Integer>l=Arrays.asList(10,21,30,41,50);
	l.stream().filter(n->n%2==0).forEach(System.out::println);
	}

}
