package com.ques;

import java.util.Scanner;

public class Q5ProductOfNums {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers to find its product: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int prd = Product(num1, num2);
        System.out.println("The product of given numbers is: " + prd);
    }
    static int Product(int num1, int num2){
        int prd1 = 0;
        prd1 = num1 * num2;
        return prd1;
    }
}
