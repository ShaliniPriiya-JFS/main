package com.forloop;

	import java.util.Scanner;

	public class Armstrong1{
		static boolean isArmStrong(int n) {
			boolean status=false;
			int sumP=0;
			int count=0;
			int temp=n;
		
			while(n>0) {//153
				count++; //1,2,3
				n=n/10; //153,15,1,0
			}
			n=temp;
			while(n>0) {
				int r=n%10;
				int power=1;
			for(int i=1;i<=count;i++) {
				power=power*r;
			}
				sumP=sumP+power;
				n=n/10;
			}
			if(sumP==temp) {
				System.out.println("the given number is armstrong ");
			}
			else {
				System.out.println("the given number is not an armstrong ");
			}
			return status;
		}

		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.println("enter a number");
			int n=sc.nextInt();
			
			isArmStrong(n);

		}

	}
