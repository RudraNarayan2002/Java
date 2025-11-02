package com.rudra;

import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
//        fun(1,2,3,4,8,5,667, 777,78);
//        multiple(2, 4 , "RUdra", "Aman", "Ashrujeet");
        demo(8,9,7);
        demo("Takemichi", "Draken");
     //   demo();// ambiguity arrises since no arguments are passed.
    }

    static void demo(int ...d) {
        System.out.println(Arrays.toString(d));
    }

    static void demo(String...f) {
        System.out.println(Arrays.toString(f));
    }


     static void multiple(int a, int b, String ...c) {
         System.out.println(Arrays.toString(c));
    }

    static void fun(int ...v){
        System.out.println(Arrays.toString(v));
    }

}
