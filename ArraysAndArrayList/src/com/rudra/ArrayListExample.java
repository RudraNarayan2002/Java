package com.rudra;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Syntax
        ArrayList<Integer> list = new ArrayList<>(15);
//        list.add(34);
//        list.add(3434);
//        list.add(76886564);
//        list.add(345675675);
//
//        list.set(2, 66);
//        list.remove(0);
//
//        System.out.println(list.contains(34));
//        System.out.println(list);

        for (int i = 0; i < 5; i++){
            list.add(sc.nextInt());
        }

        //get item at any index
        for (int i = 0; i < 5; i++){
            System.out.println(list.get(i)); //pass index here, list[index] syntax will not work here
        }

        System.out.println(list);
    }
}
