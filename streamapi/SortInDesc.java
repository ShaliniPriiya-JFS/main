package com.java8Features.streamapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortInDesc {

	public static void main(String[] args) {
		
//		List<Integer>l=Arrays.asList(15,5,30,10,25);
//		List<Integer>l1=l.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
//		System.out.println(l1);
		
		List<Integer> l = Arrays.asList(5, 10, 5, 20, 10, 30, 30);
		List<Integer>dupli=l.stream().distinct().collect(Collectors.toList());
		System.out.println(dupli);
	}

}
