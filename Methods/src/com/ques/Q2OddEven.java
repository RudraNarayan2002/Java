package com.ques;

import java.util.Scanner;

public class Q2OddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to predict odd or even: ");
        int num = sc.nextInt();
        Finder(num);
    }
    public static void Finder(int num){
        if(num % 2 == 0){
            System.out.println("The number is even.");
        }else{
            System.out.println("The number is odd.");
        }
    }
}
