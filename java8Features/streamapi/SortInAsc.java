package com.java8Features.streamapi;

import java.util.Arrays;
import java.util.List;

public class SortInAsc {

	public static void main(String[] args) {
		
		List<Integer>l=Arrays.asList(100,33,30,55);
		l.stream().sorted().forEach(System.out::println);
		
	}

}
