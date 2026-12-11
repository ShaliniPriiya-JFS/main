package com.forloop;


public class Min_Num {
	
	static void minNum() {
		int minVal=101;
		for(int i=1;i<=100;i++) {
			if(i%3==0 && i%5==0) {
			  if(i<minVal) {
				  minVal=i;
			  }
			}
			
		}System.out.println(minVal);
	}

	public static void main(String[] args) {
	minNum();

	}

}
