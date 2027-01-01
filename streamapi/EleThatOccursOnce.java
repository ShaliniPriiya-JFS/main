package com.java8Features.streamapi;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class EleThatOccursOnce {

	public static void main(String[] args) {
		
		List<Integer>l=Arrays.asList(1,2,3,3,3,3,4,4,5,6,7,8);
		List<Integer>once=l.stream().filter(n->Collections.frequency(l, n)==1).collect(Collectors.toList());
		System.out.println(once);
	}

}
