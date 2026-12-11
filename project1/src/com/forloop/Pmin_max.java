package com.forloop;

public class Pmin_max {
	
	static void minMax() {
		int minval=101;
		int max_val=0;
		for(int i=1;i<=100;i++) {
			if(i%3==0 && i%5==0) {
				if(i<minval) {
					minval=i;
				}if(i>max_val)	{
					max_val=i;
				}
			}		
		}System.out.println("min val is:"+minval);
		System.out.println("max val is:"+max_val);
	}
	


	public static void main(String[] args) {

		minMax();
		System.out.println("----------------");
		
	}

}
