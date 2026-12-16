package com.oops;
public class Car extends Vehicle {

	public Car(String name,double speed) {
		super(name,speed);
	}
	
	
	public void sunRoof() {
		System.out.println(name+"Sunroof is now open");
	}

}
