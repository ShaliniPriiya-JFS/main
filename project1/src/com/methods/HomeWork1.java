package com.methods;
import java.util.Scanner;

public class HomeWork1 {
		int sum;
		void integerMethod(int a,int b) {
			sum = a+b;
			System.out.println("sum by using int with scanner:"+sum);
			System.out.println("Integer method Completed");	
			System.out.println("_________________________________________");
		}
		void byteMethod(int c,int d) {
			sum = c+d;
			System.out.println("sum by using byte with scanner:"+sum);
			System.out.println("byte method Completed");	
			System.out.println("_________________________________________");
		}
		void shortMethod(int e,int f) {
			sum = e+f;
			System.out.println("sum by using short with scanner:"+sum);
			System.out.println("short method Completed");	
			System.out.println("_________________________________________");
		}
		void longMethod(long g,long h) {
			sum= (int) (g+h);
			System.out.println("sum by using long with scanner:"+sum);
			System.out.println("long method Completed");	
			System.out.println("_________________________________________");
		}
		void doubleMethod(double a1,double b1) {
			sum= (int) (a1+b1);
			System.out.println("sum by using double with scanner:"+sum);
			System.out.println("double method Completed");	
			System.out.println("_________________________________________");
		}
		
		
		 
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			
			System.out.print("enter a value:");
			int a = sc.nextInt();
			System.out.print("enter b value:");
			int b = sc.nextInt();
			HomeWork1 hw1 = new HomeWork1 ();
			hw1.integerMethod(a,b);
			
			System.out.print("enter a value:");
			byte c = sc.nextByte();
			System.out.print("enter b value:");
			byte d = sc.nextByte();
			hw1.byteMethod(c,d);
			
			System.out.print("enter a value:");
			short e = sc.nextShort();
			System.out.print("enter b value:");
			byte f = sc.nextByte();
			hw1.byteMethod(e,f);
			
			System.out.print("enter a value:");
			long g = sc.nextLong();
			System.out.print("enter b value:");
			long h = sc.nextLong();
			hw1.longMethod(g,h);
			
			System.out.print("enter a value:");
			double a1 = sc.nextDouble();
			System.out.print("enter b value:");
			double b1= sc.nextDouble();
			hw1.doubleMethod(a1,b1);
	}

}
