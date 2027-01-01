package com.java8Features;

@FunctionalInterface
interface In1{
	public abstract void hello();
}
//class TestIn1 implements In1{
//
//	@Override
//	public void hello() {
//		System.out.println("Hello guys!!Mock u interviews are game changers");
//	}
//	
//}

public class FunctionalInterface1 {

	public static void main(String[] args) {
		
//		In1 i=new TestIn1();
		In1 i = ()->
			System.out.println("hii guys good morning");
			System.out.println("hiii");
		i.hello();
	}

}
