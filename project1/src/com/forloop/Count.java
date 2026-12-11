package com.forloop;

public class Count {
	
	static void count() {
		int count=0;
		for(int i=1;i<=100;i++) {
			if(i%3==0) {
				if(i==30) {
					continue;
				}
				count++;
				
			}
		}System.out.println(count);
	}

	public static void main(String[] args) {
		count();

	}

}
