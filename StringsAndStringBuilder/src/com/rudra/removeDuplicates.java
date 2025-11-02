package com.rudra;

import java.util.HashSet;

public class removeDuplicates {
    public static void main(String[] args) {
        //Approach1
        String str = "programming";
        StringBuilder sb = new StringBuilder();
        str.chars().distinct().forEach(c -> sb.append((char) c));
        System.out.println(sb);

        //Approach 2
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int idx = str.indexOf(ch, i+1);
            if(idx == -1){
                sb2.append(ch);
            }
        }
        System.out.println(sb2);

        //Approach 3
        char[] arr = str.toCharArray();
        StringBuilder sb3 = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            boolean repeated = false;
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] == arr[j]){
                    repeated= true;
                    break;
                }
            }
            if(!repeated){
                sb3.append(arr[i]);
            }
        }
        System.out.println(sb3);

        //Approach 4
        StringBuilder sb4 = new StringBuilder();
        HashSet<Character> set = new HashSet<>();
        for (int i = 0; i < str.length(); i++) {
            set.add(str.charAt(i));
        }
        for (Character c: set) {
            sb4.append(c);
        }
        System.out.println(sb4);
    }
}
