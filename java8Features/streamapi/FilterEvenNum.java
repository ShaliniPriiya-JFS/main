package com.java8Features.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterEvenNum {

	public static void main(String[] args) {
		
		List<Integer>l=Arrays.asList(1,2,3,4,5,6,7,8);
		List<Integer> evenNumbers=l.stream().filter(n->n%2==0).collect(Collectors.toList());
		System.out.println(evenNumbers);
		
		
		
	}

}
