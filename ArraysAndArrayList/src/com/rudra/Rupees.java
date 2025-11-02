package com.rudra;

//Assume you have different currency notes of values Rs. 1, Rs 2, Rs. 5, Rs. 10, Rs. 20,
//Rs. 50 and Rs. 100 respectively. Write a program to calculate the minimum number of
//currency notes required to make a certain amount of Rs X.

import java.util.*;
        public class Rupees {
            public static void countCurrency(int amount)
            {
                int[] notes = new int[]{  100, 50, 20, 10, 5, 2 , 1 };
                int[] noteCounter = new int[7];

                for (int i = 0; i < 7; i++) {
                    if (amount >= notes[i]) {
                        noteCounter[i] = amount / notes[i];
                        amount = amount - noteCounter[i] * notes[i];
                    }
                }

                // Print notes
                System.out.println("Currency notes required ");
                for (int i = 0; i < 7; i++) {
                    if (noteCounter[i] != 0) {
                        System.out.println(notes[i] + " : "
                                + noteCounter[i]);
                    }
                }
            }

            public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the amount");
                int amount = sc.nextInt();
                countCurrency(amount);
            }
        }