package com.forloop;

public class Sum {
	
	static void sum() {
		int count =0;
		for(int i=1;i<=100;i++) {
			
			if(i%3==0 && i%5==0) {
				if(i==60) {
					continue;
				}count++;
			}
		}System.out.println(count);
	}

	public static void main(String[] args) {
		sum();

	}

}
