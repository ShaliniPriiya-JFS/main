package com.forloop;

import java.util.Scanner;

public class Electricitybill {
	static int units;
	static int cost;
	static int rpu;;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("type of the switch :"+"\nDomestic"+"\nCommercial");
		System.out.println("enter the type of the switch");

		String type = sc.next();
		System.out.println("enter the units");
		int units = sc.nextInt();
		
		switch(type) {
		case "Domestic"->{
			if(units <=100) {
				rpu=2;
				cost = units*rpu;
				System.out.println("the rate per unit is:"+rpu);
				System.out.println("the units consumed:"+units);
				System.out.println("te total cost     :"+cost);
			}else if(units>=300) {
				rpu=3;
				cost = units*rpu;
				System.out.println("the rate per unit is:"+rpu);
				System.out.println("the units consumed:"+units);
				System.out.println("te total cost     :"+cost);
			}
			
		}
		case "Commercial" ->{
			if (units<100) {
				rpu=4;
				cost = units*rpu;
				System.out.println("the rate per unit is:"+rpu);
				System.out.println("the units consumed:"+units);
				System.out.println("te total cost     :"+cost);
			}else if(units>=100 && cost<=300) {
				rpu=6;
				cost = units*rpu;
				System.out.println("the rate per unit is"+rpu);
				System.out.println("the units consumed:"+units);
				System.out.println("te total cost     :"+cost);			}
		}	
		}	
	}

}
