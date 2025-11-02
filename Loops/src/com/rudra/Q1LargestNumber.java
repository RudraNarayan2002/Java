package com.rudra;

import java.util.Scanner;

public class Q1LargestNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        //Q: print largest among 3

//        int max = a;
//        if(b > max){
//            max = b;
//        }
//        if(c > max){
//            max = c;
//        }
//        System.out.println("The maximum number is: " + max);

//        int max = 0;
//        if(a > b){
//            max = a;
//        }else {
//            max = b;
//        }
//
//        if(c > max){
//            max = c;
//        }
//        System.out.println(max);

        int max = Math.max(c, Math.max(a,b));
        System.out.println(max);

    }
}
