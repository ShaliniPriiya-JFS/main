package com.forloop;

public class P3 {

	public static void main(String[] args) {
		int min_val=101;
		int max_val=0;
		
		for(int i=1;i<=100;i++) {
			if(i%3==0&&i%5==0) {
				if(i==30) {
					continue;		
				}
				if(i<min_val) {
					min_val=i;
				}if(i>max_val) {
					max_val=i;
				}
				
			}
		}
		System.out.println(min_val);
		System.out.println(max_val);

	}

}
