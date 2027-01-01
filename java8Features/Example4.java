package com.java8Features;


interface In4{
	public abstract int sqrt(int i);
}
public class Example4 {

	public static void main(String[] args) {
		
		In4 i1=(i)->{
			int sqrt=i*i;
			return sqrt;
		};
//		int sqrt=10*10;
		System.out.println(i1.sqrt(10));

	}

}
