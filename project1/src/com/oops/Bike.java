package com.oops;

public class Bike extends Vehicle{

	Bike(String name, double speed) {
		super(name, speed);
	}

	public void doWheelie() {
		System.out.println(name+"is doing a wheelie");

	}

}
