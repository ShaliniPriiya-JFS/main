package com.forloop;
import java.util.Random;
import java.util.Scanner;

public class Mini_game_project {
	public static void main(String[] args) {
		Random r = new Random();
		Scanner sc= new Scanner(System.in);

		int random = r.nextInt(1,11);
		
		for(int i=1;i<=3;i++) {
			System.out.println("enter a number between 1 and 10:");
			int number = sc.nextInt();
			
			if(random==number) {
				System.out.println("******YOU WON******");
				break;
			}else if(i==1){
				System.out.println("YOU HAVE 2 MORE CHANCES");		
			}else if(i==2) {
				System.out.println("YOU HAVE ONE MORE CHANCE");
			}else {
				System.out.println("BETTER LUCK NEXT TIME");
			}
		}

	}

}
