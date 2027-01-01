package com.java8Features.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class FilterMapReduce1 {

	public static void main(String[] args) {
		List<Integer>l=Arrays.asList(1,2,3,4,5,6,7,8,9);
		Stream<Integer>s=l.stream();
		int sum=s.filter(n->n%2==0).map(n->n*n).reduce(0, Integer::sum);
		System.out.println(sum);
	}

}
