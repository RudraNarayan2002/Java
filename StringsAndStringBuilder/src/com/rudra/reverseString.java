package com.rudra;

public class reverseString {
    public static void main(String[] args) {
        String string = "Hello World";
        System.out.println(reverse1(string));
        reverse2(string);
        reverse3(string);
        reverse4(string);
    }
    public static String reverse1(String s){
        String revStr = "";
        char[] chStr = s.toCharArray();
        for (int i = chStr.length-1; i >= 0 ; i--) {
            revStr += chStr[i];
        }
        return revStr;
    }

    public static void reverse2(String s){
        for (int j = s.length()-1; j >= 0; j--) {
            System.out.print(s.charAt(j));
        }
        System.out.println();
    }

    public static void reverse3(String s){
        StringBuffer sb = new StringBuffer(s);
        System.out.println(sb.reverse());
    }

    public static void reverse4(String s){
        StringBuilder stringbuilder = new StringBuilder(s);
        System.out.println(stringbuilder.reverse());
    }
}
