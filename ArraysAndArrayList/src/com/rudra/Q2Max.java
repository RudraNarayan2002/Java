package com.rudra;

public class Q2Max {
    public static void main(String[] args) {
        int[] arr = {1,23,44,54,16};
        System.out.println(max(arr));
    }

    //imagine that arr is not empty
    static int max(int[] arr){
        if(arr.length == 0){
            return -1;
        }

        int maxVal = arr[0];
        for (int i = 0; i < arr.length; i++){
            if(arr[i] > maxVal){
                maxVal = arr[i];
            }
        }
        return maxVal;
    }
}
