package com.forloop;

public class Demo {
	//Find the largest number between 1 and 100 that is divisible by both 3 and 5.	
	static void divisible() {
		int count =0;
		int max_val=0;

		for(int i=1;i<=100;i++) {
			if(i%3==0 && i%5==0 ) {
				count++;	
				if(i>max_val) {
					max_val = i;
				}
		}	
			}					System.out.println(max_val);
			
			
	}

	public static void main(String[] args) {
		
		 divisible();

	}

}
