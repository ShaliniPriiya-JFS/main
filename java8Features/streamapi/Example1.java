package com.java8Features.streamapi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Example1 {

	public static void main(String[] args) {
        //2.Write a Java Program using Comparator 
		//find the Max element in a given list
		
		List<Integer>l=Arrays.asList(10,20,30,90,40,50,70);
		
		List<Integer>l1=l.stream().sorted((a,b)->a-b).collect(Collectors.toList());
				         
		System.out.println(l1.get(l.size()));

	}

}
