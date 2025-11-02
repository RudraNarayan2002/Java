package com.rudra;

public class Comparison {
    public static void main(String[] args) {
        String a = "Rudra";
        String b = "Rudra";
        String c = a;
        System.out.println(c == a);
        // ==
       // System.out.println(a == b);
        String name1 = new String("Rudra");
        String name2 = new String("Rudra");
        System.out.println(name1 == name2);
        System.out.println(name1.equals(name2));
        System.out.println(name1.charAt(0));
    }
}
