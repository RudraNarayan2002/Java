package com.rudra;

public class Overloading {
    public static void main(String[] args) {
        fun(68);
        fun("Tanjiro");
    }
    static void fun(int a){
        System.out.println(a);
    }
    static void fun(String name){
        System.out.println(name);
    }
}
// Function overloading is decided at compile time