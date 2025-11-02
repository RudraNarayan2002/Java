package com.rudra;

import java.util.Arrays;

public class sortStringCharInAlphabeticalOrder {
    public static void main(String[] args) {
        String str = "rudra";
        char[] arr = str.toCharArray();
        char temp;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i] > arr[j]){
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));

        //Approach2
        char[] arr2 = str.toCharArray();
        Arrays.sort(arr2);
        System.out.println(Arrays.toString(arr2));
    }
}

