package com.rudra;

public class removeSpace {
    public static void main(String[] args) {
        String str = "j      a     v                  a";
        String plainStr = str.replaceAll("\\s", ""); // "\\s" represents single space.Represents unicode value
        System.out.println(plainStr);
    }
}
