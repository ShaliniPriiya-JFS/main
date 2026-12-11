package com.forloop;

public class Pfinding1stnumdiv {
	
	static void find() {
		int minval=101;
		for(int i=1;i<=100;i++) {
			System.out.println(i);

			if(i%3==0 && i%5==0) {
				break;
			}
			
		}
	}

	public static void main(String[] args) {
		find();

	}

}
