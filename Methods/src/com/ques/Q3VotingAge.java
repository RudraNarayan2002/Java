package com.ques;

import java.util.Scanner;

public class Q3VotingAge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age to check voting eligibility: ");
        int age = sc.nextInt();
        sc.close();
        Eligible(age);
    }

    static void Eligible(int age) {
        if (age > 18) {
            System.out.println("Eligible to vote.");
        } else {
            System.out.println("Not eligible to vote.");
        }
    }
}
