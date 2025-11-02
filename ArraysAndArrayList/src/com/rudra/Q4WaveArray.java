package com.rudra;

import java.util.Arrays;

public class Q4WaveArray {
    public static void main(String[] args) {

        int[] arr = {10, 90, 49, 2,1,5,23};
        int n = arr.length;

        System.out.println("Before execution the array is: ");
        System.out.println(Arrays.toString(arr));

        sortInWave(arr, n);

        System.out.println("After execution the array is: ");
        System.out.println(Arrays.toString(arr));
    }

    static void sortInWave(int[] arr, int n) {
        Arrays.sort(arr);
        for (int i = 0; i < n-1; i += 2) {
            swap(arr, i,i+1);
        }
    }

    static void swap(int[] arr,int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

}
