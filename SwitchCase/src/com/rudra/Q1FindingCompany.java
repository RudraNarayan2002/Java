package com.rudra;

import java.util.Scanner;

public class Q1FindingCompany {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter car model: ");
        String car = sc.next();

        switch (car) {
            case "Swift" -> System.out.println("Maruti-Suzuki");
            case "Camry" -> System.out.println("Toyota");
            case "Slavia" -> System.out.println("Skoda");
            case "Duster" -> System.out.println("Renault");
            default -> System.out.println("Please enter valid car model");
        }
    }
}
