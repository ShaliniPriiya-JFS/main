package com.forloop;

//Find the smallest odd number between 1 and 100 that is greater than 50.

public class SumofEve {
	
		
	public static void main(String[] args) {
		int small=101;
		for(int i=50;i<=100;i++) {
			if(i%2!=0) {
				if(i<small) {
				small=i;
			}
			}
			
		}System.out.println(small);

	}

}
