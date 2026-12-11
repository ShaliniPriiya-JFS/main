package com.forloop;

public class Pdivby5 {
	static void div() {
		for(int i=1;i<=50;i++) {
			if(i%5==0) {
				if(i==25) {
					continue;
				}System.out.println(i);
			}
			}
		}

	public static void main(String[] args) {
		div();
	}

}
