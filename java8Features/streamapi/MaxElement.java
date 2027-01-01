package com.java8Features.streamapi;

import java.util.Arrays;
import java.util.List;

public class MaxElement {

	public static void main(String[] args) {
		List<Integer>l=Arrays.asList(10,20,40,22);
		int large=l.stream().max((a,b)->a.compareTo(b)).get();
		System.out.println(large);
	}

}
