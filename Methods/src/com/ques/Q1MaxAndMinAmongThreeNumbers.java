package com.ques;

import java.util.Scanner;

public class Q1MaxAndMinAmongThreeNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();

        int largest = largest(num1, num2, num3);
        int smallest= smallest(num1, num2, num3);

        System.out.println("The maximum among the given three numbers is: " + largest);
        System.out.println("The minimum among the given three numbers is: " + smallest);
    }

    //largest number
    static int largest(int num1, int num2, int num3){
        int max = Integer.MIN_VALUE;

        if ((num1 > num2) && (num1 > num3)) {
            max = num1;
        } else if ((num2 > num1) && (num2 > num3)) {
            max = num2;
        } else {
            max = num3;
        }
        return max;
    }

    //smallest number
    static int smallest(int num1, int num2, int num3){
        int min = Integer.MAX_VALUE;
        if((num1 < num2) && (num1 < num3)){
            min = num1;
        } else if ((num2 < num1) && (num2 < num3)){
            min = num2;
        }else{
            min = num3;
        }
        return min;
    }
}
