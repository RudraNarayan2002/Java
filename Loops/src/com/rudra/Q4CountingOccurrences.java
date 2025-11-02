package com.rudra;

import java.util.Scanner;

public class Q4CountingOccurrences {
    public static void main(String[] args) {
        int rem, count = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num = sc.nextInt();
        System.out.println("Enter the digit to find its occurrences: ");
        int occ = sc.nextInt();

        while(num > 0){
            rem = num % 10;
            if(rem == occ){
                count++;
            }
            num /= 10;
        }
        System.out.println("The number of occurrences is : " + count);
    }
}
