package com.rudra;

import java.util.Arrays;
import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[6];
        arr[0] = 12;
        arr[1] = 22;
        arr[2] = 32;
        arr[3] = 42;
        arr[4] = 52;
        arr[5] = 62;
        //internally stored in this way: [12,22,32,42,52,62]
        System.out.println(arr[4]);

        //input using for loop:

//        for(int i = 0; i < arr.length; i++){
//            arr[i] = sc.nextInt();
//        }
//
//        System.out.println(Arrays.toString(arr));

//        for(int i = 0; i < arr.length; i++){
//            System.out.print(arr[i] + " ");
//        }

//        for (int num: arr) { //for every element in array , print the element
//            System.out.print(num + " "); //here num represents element of the array
//        }


        //array of objects
        String[] str = new String[4];
        for (int i = 0; i < str.length; i++){
            str[i] = sc.next();
        }
        System.out.println(Arrays.toString(str));

        //modify
        str[1] = "Aneesh";
        System.out.println(Arrays.toString(str));

    }
}
