package com.java8Features.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SkipLimit {

	public static void main(String[] args) {
		
		List<Integer>l=Arrays.asList(2,4,6,8,10,12,14,16);
		List<Integer>l1=l.stream().skip(3).limit(2).collect(Collectors.toList());
		System.out.println(l1);
	}

}
