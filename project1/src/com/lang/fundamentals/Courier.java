package com.lang.fundamentals;

public class Courier {
	String customerName;
	int courierId;
	String source;
	String destination;
	int weight;
	int deliveryAmount;
	static int totalcouriers;
	static int totalWeight ;
	static int totalAmtCollec;
	static int priceperkg = 100;
	
	static {
		System.out.println("Welcome to Quickship Courier");
	}
	
	void bookCourier(){
		deliveryAmount =weight*priceperkg;
		totalcouriers++;
		totalAmtCollec=totalAmtCollec+deliveryAmount;
		totalWeight =totalWeight+weight;
		System.out.println("Booking was succesfully done");
	}
	
	void displayDetails() {
		System.out.println("Name of the customer       :"+customerName);
		System.out.println("courier id is              :"+courierId);
		System.out.println("source address is          :"+source);
		System.out.println("destination adrdress is    :"+destination);
		System.out.println("weight                      :"+weight   );
		System.out.println("delivery amount should be  :"+deliveryAmount);
	}
	static void displayTodayColl() {
		System.out.println("totalcouriers               :"+totalcouriers);
		System.out.println("total weight is             :"+totalWeight);
		System.out.println("total amount collected is   :"+totalAmtCollec);
	}
	

	public static void main(String[] args) {
		
		Courier c1 = new Courier();
		c1.customerName = "Doritha";
		c1.courierId = 100;
		c1.source = "chennai";
		c1.destination="HYD";
		c1.weight = 10;
		c1.deliveryAmount=100;
		totalWeight = 10;
		c1.bookCourier();
		c1.displayDetails();
		displayTodayColl();
		System.out.println("***************************************************");
		
		Courier c2 = new Courier();
		c2.customerName = "Sandhya";
		c2.courierId = 101;
		c2.source = "Nellore";
		c2.destination="Banglore";
		c2.weight = 20;
		c2.deliveryAmount=200;
		totalWeight = 10;
		c2.bookCourier();
		c2.displayDetails();
		displayTodayColl();
		
		
		
		

	}

}
