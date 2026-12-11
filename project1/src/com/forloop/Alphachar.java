package com.forloop;

public class Alphachar {

	public static void main(String[] args) {
		int count =0;
		for(char i ='A';i<='Z';i++) {
			count++;
			if(count%2==0) {
			System.out.println(count+"->"+i);
			}
			
		}
//		int count=0;
//		for(char c ='A';c<='z';c++) {
//			count++;
//			if(count%2==0) {
//			System.out.println(count + "->"+ c);}
//		}
	}

	
}
