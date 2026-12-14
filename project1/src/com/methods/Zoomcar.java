package com.methods;
import java.util.Scanner;

public class Zoomcar {
	
//	String compName(String name) {
//		return name;
//	}
	String compName() {
		return "google";
	}
	
	
	int Cost(int cost) {
		return cost;
	}
	
	int noOfDays(int days) {
		return days;
	}
	
	int rentalCost(int cost,int days) {
		int Rcost = cost*days;
		return Rcost;
	}
	
	int insurance(int fee) {
		return fee;
	}
	int totalCost(int Rcost,int fee) {
		int TC = Rcost +fee;
		return TC;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Zoomcar Z1 = new Zoomcar();
		
	
//		System.out.println("enter company name     :");
//		String compName = sc.nextLine();
		String s6=Z1.compName();
		System.out.println("enter company name :"+s6);

				
		int s1=Z1.Cost(1500);
		System.out.println(s1);
		System.out.println("enter no.of days    :");
		int days = sc.nextInt();
		int s2 = Z1.noOfDays(days);
		System.out.println("enter the no.of days   :"+s2);
		int s3 =Z1.insurance(500);
		System.out.println("the fixed insurance amount is :"+s3);
		
		int s4 =Z1.rentalCost(s1, s2);
		System.out.println("the rental cost is :"+s4);
		
		int s5=Z1.totalCost(s4,s3 );
		System.out.println("the total cost is   :"+s5);
				
		
	}
	
	

}
