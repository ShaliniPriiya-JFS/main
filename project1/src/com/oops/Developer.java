package com.oops;

public class Developer extends Employee{
	String programmingLang;
	
	Developer(int empid, String empName, double salary,String programmingLang) {
		super(empid, empName, salary);
		this.programmingLang=programmingLang;
	}

 public void displayEmpDetails() {
	
		System.out.println("The employee id is:"+ empid);
		System.out.println("The employee name is:"+empName);
		System.out.println("The employee salary is:"+salary);
		System.out.println("The programming lang is:"+programmingLang);
	}

	public static void main(String[] args) {
		Developer d = new Developer(100,"shalini",200000,"java");
		d.displayEmpDetails();

	}

}
