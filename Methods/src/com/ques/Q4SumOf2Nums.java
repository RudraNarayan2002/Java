package com.ques;

import java.util.Scanner;

public class Q4SumOf2Nums {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2 numbers to find their sum");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        Sum(num1, num2);

    }
    static void Sum(int num1, int num2){
        int sum = 0;
        sum = num1 + num2;
        System.out.println("Sum of 2 numbers is: " + sum);
    }
}
