package com.rudra;

import java.util.Scanner;

public class Q6Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Take input from user till user does not press X or x
        int ans = 0;
        while(true){
            //Take operator as input
            System.out.println("Enter the operator: ");
            char op = sc.next().trim().charAt(0);
            if(op == '+' || op == '-' || op == '*' || op == '/' || op == '%'){
                // input two numbers
                System.out.println("Enter two numbers: ");
                int num1 = sc.nextInt();
                int num2 = sc.nextInt();

                if(op == '+'){
                    ans = num1 + num2;
                }

                if(op == '-'){
                    ans = num1 - num2;
                }

                if(op == '*'){
                    ans = num1 * num2;
                }

                if(op == '/'){
                    ans = num1 / num2;
                }

                if(op == '%'){
                    ans = num1 % num2;
                }
            }else if (op == 'X' || op == 'x'){
                break;
            }else {
                System.out.println("Invalid operation!");
            }
            System.out.println(ans);
        }
    }
}
