package com.rudra;
import java.util.Scanner;
public class Loops {
    public static void main(String[] args) {
        /*
        Syntax of for loop:
        for(initialisation; condition; increment/decrement) {
        //body
        }
         */

        //Q: print numbers from 1 to 100:
//        for(int i=1; i<=5; i++){
//            System.out.println(i);
//        }

        //Q: print numbers from 1 to n
        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the last number till it has to be printed: ");
//        int num = sc.nextInt();
//        for (int i=0; i<=num; i++){
//            System.out.println(i);
//        }

        /*
        Syntax for while loop:
        while(condition) {
        //body
        }
         */

//        int num = 1;
//        while(num <= 10) {
//            System.out.println(num);
//            num++;
//        }

        /*
        Syntax for do-while loop:
        do{
          //body
        }while(condition);
         */

        int n = 1;
        do{
            System.out.println(n);
            n++;
        }while(n<=7);
    }
}
