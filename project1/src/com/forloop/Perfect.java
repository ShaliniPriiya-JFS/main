package com.forloop;

public class Perfect {
	int n = 100;
	
	static boolean isPerfect(int n) {
		int sum =0;
//		int max=0;
		for(int i=1;i<=n/2;i++) {
		if(n%i==0) {
			sum = sum+i;
//			if(i>max) {
//				max=i;
//				System.out.println(max);
//			}
		}
	}
	return sum==n;
	}

	public static void main(String[] args) {
		int count =0;
		for(int i=1;i<=100;i++) {
			if(isPerfect(i)) {
				count++;
				if(count==2) {
					System.out.println(i);
					break;
				}
			}
		}
		
		System.out.println("count:"+count);
		
	}

}
