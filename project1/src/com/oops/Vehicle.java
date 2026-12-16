package com.oops;

public class Vehicle {
	String name;
	double speed;
	
	Vehicle(String name,double speed) {
		this.name=name;
		this.speed = speed;
	}
	
	public void start() {
		System.out.println(name+"started");
	}
	
	public void stop() {
		System.out.println(name+"stopped");
	}

	public void display() {
		System.out.println("vehicle"+name+"speed"+speed+"km/hr");
	}

}
