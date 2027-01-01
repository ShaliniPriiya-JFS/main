package com.java8Features.streamapi;

import java.util.*;
import java.util.stream.Collectors;

public class SortAsList {

	public static void main(String[] args) {
		
		List<String>l=Arrays.asList("MANGO","BANANA","PAPAYA","GUAVA","ORANGE","PINEAPPLE","MUSKMELON");
		List<String>l1=l.stream().sorted().collect(Collectors.toList());
		System.out.println(l1);
		
	}

}
