package com.rudra;

import java.util.Scanner;

public class FibonacciNo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number to find fibonacci: ");
        int num = in.nextInt();
        System.out.println(num + "'s fibonacci number is: ");

        System.out.println(fibo(num));
    }
    static int fibo(int n){
        // base case
        if (n < 2){
            return n;
        }
        return fibo(n-1) + fibo(n-2);
    }
}
