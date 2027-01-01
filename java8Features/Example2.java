package com.java8Features;

@FunctionalInterface
interface In2{
	public abstract int add(int i,int j);
}

//class Test implements In2{
//
//	@Override
//	public int add(int i, int j) {
//		int sum=0;
//		sum=i+j;
//		return sum;
//	}
//	
//}
public class Example2 {

	public static void main(String[] args) {
		
//		In2 i1=(i,j)->{
//			int sum=i+j;
//			return sum;
//		};
//		int sum=i1.add(10, 20);
//		System.out.println("The sum of two num is:"+sum);
		
		In2 i2=(i,j)->{
			int sum =i+j;
			return sum;
		};
		int sum=i2.add(10, 20);
		System.out.println("sum of two numbers:"+sum);
		
	}

}
