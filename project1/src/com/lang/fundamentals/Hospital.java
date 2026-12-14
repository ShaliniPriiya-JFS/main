package com.lang.fundamentals;
import java.util.Scanner;
public class Hospital {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the age of the patient:");
        int age = sc.nextInt();

        if (age < 0) {

            System.out.println("Invalid Age");

        } else if (age >= 18) {

            System.out.println("Enter the type of the patient:");
            System.out.println("1. Regular\n2. Emergency");

            int type = sc.nextInt();

            switch (type) {

                case 1 -> {

                    System.out.println("The type of the patient is Regular");

                    System.out.println(
                        "Appointment availability:\n1. Available\n2. Not Available"
                    );

                    int availability = sc.nextInt();

                    switch (availability) {

                        case 1 ->
                            System.out.println("Regular Appointment Confirmed");

                        case 2 ->
                            System.out.println("Please Select Another Slot");

                        default ->
                            System.out.println("Invalid Appointment Availability");
                    }
                }

                case 2 -> {

                    System.out.println("The type of the patient is Emergency");

                    System.out.println(
                        "Appointment availability:\n1. Available\n2. Not Available"
                    );

                    int availability = sc.nextInt();

                    switch (availability) {

                        case 1 ->
                            System.out.println("Emergency Appointment Confirmed");

                        case 2 ->
                            System.out.println("Emergency Slot Not Available");

                        default ->
                            System.out.println("Invalid Appointment Availability");
                    }
                }

                default ->
                    System.out.println("Invalid Patient Type");
            }

        } else {
            System.out.println("Patient must be 18 or above");
        }

        sc.close();
    }
}