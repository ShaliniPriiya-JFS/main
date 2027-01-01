package com.java8Features.streamapi;

import java.util.Arrays;
import java.util.List;

public class SumOfSquaresOdAllEvenumbers {

	public static void main(String[] args) {
		List<Integer>l=Arrays.asList(0,1,2,3,4);
		int sum=l.stream().filter(n->n%2==0).map(n->n*n).reduce(0,Integer::sum);
		System.out.println(sum);
		
	}

}
