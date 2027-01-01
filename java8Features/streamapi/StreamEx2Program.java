package com.java8Features.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamEx2Program {

	public static void main(String[] args) {
		
		List<String>names=Arrays.asList("shalini","priya","vikas","chinnu","chaithu","ammu");
		Stream<String>stream1=names.stream();
		List<String>filter=stream1
				.filter(n->n.startsWith("s"))
				.collect(Collectors.toList());
		
		System.out.println(filter);
	}

}
