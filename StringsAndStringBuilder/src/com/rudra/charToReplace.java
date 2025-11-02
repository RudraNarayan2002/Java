package com.rudra;

import java.util.Arrays;

public class charToReplace {
    public static void main(String[] args) {
        String str = "opentext";
        char chartoreplace = 't';

        if(str.indexOf(chartoreplace) == -1){
            System.out.println("Given char is not present in string");
            System.exit(0);
        }

        //logic to replace character occurence
        int count1 = 1;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(ch == chartoreplace){
                str = str.replaceFirst(String.valueOf(chartoreplace), String.valueOf(count1));
                count1++;
            }
        }
        System.out.println(str);


//        char[] arr = str.toCharArray();
//        int count = 1;
//        for (int i = 0; i < arr.length; i++) {
//            if(arr[i] == chartoreplace){
//                arr[i] = String.valueOf(count).charAt(0);
//                count++;
//            }
//        }
//        System.out.println(Arrays.toString(arr));
    }
}
