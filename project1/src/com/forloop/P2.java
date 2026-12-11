package com.forloop;

public class P2 {
	static void p2() {
		int large=101;
	for(int i=1;i<=100;i++) {
		if(i%3==0&&i%5==0) {
			if(i==15) {
				continue;
			}if(i<large) {
				large=i;
			}
		
		
	}}System.out.println(large);
	}
	public static void main(String[] args) {
		p2();

	}

}
