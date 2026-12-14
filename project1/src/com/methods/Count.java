package com.methods;

public class Count {
	static int count;
	//compiler calls constructor
	
	Count(){
		count =count+1;
	}

	public static void main(String[] args) {
		Count c1 = new Count();
		Count c2 = new Count();
		System.out.println("The count of the objects are:"+count);

	}

}
