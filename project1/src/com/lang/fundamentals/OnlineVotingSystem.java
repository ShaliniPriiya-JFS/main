package com.lang.fundamentals;
import java.util.Scanner;

public class OnlineVotingSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name of the person:");
		String name = sc.nextLine();
		System.out.println("Enter the age of the person:");
		int age = sc.nextInt();
	
		if(age >= 18) {
			System.out.println("Eligible for voting");
			
			System.out.println("Enter the gender M or F:");
			char gender = sc.next().charAt(0);

			if(gender== 'M' || gender =='F') {
				System.out.println("Valid gender");
				
				System.out.println("Enter the voter Id:");
				String voterId = sc.next();	
				
				System.out.println("1. shalini\n2. doritha\n3. sandhya\n4. chandana");				System.out.println("enter your option");
				int vote=sc.nextInt();
				switch(vote) {
				
				case 1 -> System.out.println("voted for shalini");
				case 2 -> System.out.println("voted for doritha");
				case 3 -> System.out.println("voted for sandhya");
				case 4 -> System.out.println("voted for chandana");
				default->System.out.println("thanks for voting ");
		
				}
			}else {
				System.out.println("not eligible for voting");
			}
		}else {
			System.out.println("not eligible for voting");
		}
		
	}

}
