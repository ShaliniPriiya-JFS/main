package com.methods;

import java.util.Scanner;

public class Task {
	    String customerName;
	    double loanAmount;
	    double interestRate;
	    double loantenure; 
	   
	    
	    double calcInterest(double loanAmount, double interestRate, double loantenure) {
	        double simpleInterest = loanAmount * interestRate * loantenure / 100;
	        return simpleInterest;
	    }
	    
	    double calcTotalAmo(double simpleInterest) {
	       double totalPayableAmount = loanAmount + simpleInterest;
	        return totalPayableAmount;
	    }
	   
	    double calcMonthlyEmi(double totalPayableAmount, double loantenure) {
	        double emi = totalPayableAmount / (loantenure * 12);
	        return emi;

	    }
	    void LoanSummary(double simpleInterest, double totalamount, double emi) {
	        System.out.println("Simple Interest    : " + simpleInterest);
	        System.out.println("Total Amount       : " + totalamount);
	        System.out.println("Monthly EMI        : " + emi);
	    }

	public static void main(String[] args) {
		Task t1 = new Task();
		t1.customerName="doritha";
		t1.loanAmount =10000;
		t1.interestRate = 5;
		t1.loantenure = 3;
		double interest=t1.calcInterest(t1.loanAmount,t1.interestRate,t1.loantenure);
		double totalPayableAmo= t1.calcTotalAmo(interest);
		double calcMonthlyEmi = t1.calcMonthlyEmi(totalPayableAmo,t1.loantenure);
		t1.LoanSummary(interest,totalPayableAmo,calcMonthlyEmi);
		
		
	}

}
