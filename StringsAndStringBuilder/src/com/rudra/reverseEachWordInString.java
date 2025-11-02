package com.rudra;

public class reverseEachWordInString {
    public static void main(String[] args) {
        String str = "Java Code";
        String strRev = "";
        String[] words = str.split(" ");
        for (String word: words) {
            String revWord = "";
            for (int i = word.length()-1; i >=0 ; i--) {
                revWord += word.charAt(i);
            }
            strRev = strRev + revWord + " ";
        }
        System.out.println(strRev);
    }
}
