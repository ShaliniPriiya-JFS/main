package com.java8Features.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SquareOfEachNumber1 {

	public static void main(String[] args) {
		List<Integer>l=Arrays.asList(10,11,22,33,55);
		List<Integer>l1=l.stream().map(n->n*n).collect(Collectors.toList());
		System.out.println(l1);
	}

}
