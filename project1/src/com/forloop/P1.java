package com.forloop;

public class P1 {
	static void One() {
		for(int i=1;i<=50;i++) {
			if(i%3==0) {
				if(i==15) {
					continue;
				}System.out.println(i);
				if(i==30)
					break;
			}
		}
	}

	public static void main(String[] args) {
		One();

	}

}
