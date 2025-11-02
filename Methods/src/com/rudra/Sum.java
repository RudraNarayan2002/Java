package com.rudra;

import java.util.Scanner;

public class Sum {

    public static void main(String[] args) {
//	      int ans = sum2();
//        System.out.println(ans);
        int total = sum3(20, 50);
        System.out.println(total);
    }

    //pass the value of numbers when you are calling the method in main()
    static int sum3(int a, int b) {
        int sum = a + b;
        return sum;
    }

    //return the value
    static int sum2() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number 1: ");
        int num1 = sc.nextInt();
        System.out.print("Enter number 2: ");
        int num2 = sc.nextInt();
        int sum = num1 + num2;
        return sum;
//        System.out.println("This will never execute");
    }

    static void sum() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number 1: ");
        int num1 = sc.nextInt();
        System.out.print("Enter number 2: ");
        int num2 = sc.nextInt();
        int sum = num1 + num2;
        System.out.println("Sum is: " + sum);
    }


    /*

    return_type name () {
    //body
    return statement;
    }

     */
}
