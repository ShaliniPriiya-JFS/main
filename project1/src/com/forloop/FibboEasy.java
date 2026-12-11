package com.forloop;

import java.util.Scanner;

public class FibboEasy {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter which series number you want:");
        int n = sc.nextInt();

        int n1 = 0;
        int n2 = 1;
        int sum = 0;

        if (n == 1) {
            System.out.println("nth value: " + n1);
        } else if (n == 2) {
            System.out.println("nth value: " + n2);
        } else {
            for (int i = 3; i <= n; i++) {
                sum = n1 + n2;
                n1 = n2;
                n2 = sum;
            }
            System.out.println("nth value: " + n2);
        }

        sc.close();
    }
}
