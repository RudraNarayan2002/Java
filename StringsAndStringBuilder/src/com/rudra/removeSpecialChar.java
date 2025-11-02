package com.rudra;

public class removeSpecialChar {
    public static void main(String[] args) {
        String str = "ja#@$%^&*va";
        String plainStr = str.replaceAll("[^a-zA-Z0-9]", "");
        System.out.println(plainStr);
    }
}
