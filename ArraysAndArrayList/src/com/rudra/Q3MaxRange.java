package com.rudra;

public class Q3MaxRange {
    public static void main(String[] args) {
        int[] arr = {1,23,44,54,16};
        System.out.println(MaxRange(arr, 0, 3));
    }

    static int MaxRange(int[] arr, int start, int end) {
        if(end > start){
            return  -1;
        }

        if(arr == null){
            return -1;
        }

        int maxVal = arr[start];
        for (int i = start; i <= end; i++){
            if(arr[i] > maxVal){
                maxVal = arr[i];
            }
        }
        return maxVal;
    }
}
