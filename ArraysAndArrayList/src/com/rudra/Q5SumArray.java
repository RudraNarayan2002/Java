package com.rudra;
import java.util.Arrays;
import java.util.Scanner;
public class Q5SumArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Your array is: ");
        System.out.println(Arrays.toString(arr));
        SumOfArrayElements(arr,n);
    }

    static void SumOfArrayElements(int[] arr, int n) {
        int sum = 0;
        for (int i = 0; i < n; i++) {
           sum = sum + arr[i];
        }
        System.out.println("Sum Array elements is: " + sum);
    }
}
