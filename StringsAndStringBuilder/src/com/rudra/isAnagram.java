package com.rudra;

import java.util.Arrays;

public class isAnagram {
    public static void main(String[] args) {
        String str1 = "Helo";
        String str2 = "oeHll";
        boolean status = true;
        if (str1.length() != str2.length()) {
            status = false;
        } else {
            String str1L = str1.toLowerCase();

            String str2L = str2.toLowerCase();

            char[] arr1 = str1L.toCharArray();
            char[] arr2 = str2L.toCharArray();

            Arrays.sort(arr1);
            Arrays.sort(arr2);

            status = Arrays.equals(arr1, arr2);
        }
        if (status) {
            System.out.println("Given strings are anagram.");
        } else {
            System.out.println("Given strings are not anagram.");
        }
    }
}
