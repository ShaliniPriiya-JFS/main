package com.forloop;

import java.util.Scanner;

public class Evcount {

	    public static void main(String[] args) {
	    	Scanner sc = new Scanner(System.in);
	    	System.out.println("enter a num");
	    	int n = sc.nextInt();
	        int count = 0;

	        for (; n > 0; n = n / 10) {

	            int r = n % 10;

	            if (r % 2 == 0) {
	                count++;
	            }
	        }

	        System.out.println(count);
	    }
	}