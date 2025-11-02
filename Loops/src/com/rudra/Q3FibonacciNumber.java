package com.rudra;

import java.util.Scanner;

public class Q3FibonacciNumber {
    public static void main(String[] args) {
//        Q: find nth fibonacci number:
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the desired fibonacci number: ");
        int n = sc.nextInt();
        int a = 0;
        int b = 1;
        int flag = 2;

        while(flag <= n){
            int temp = b;
            b += a;
            a = temp;
            flag++;
        }
        System.out.println(b);
    }
}
