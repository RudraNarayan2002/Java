package com.rudra;

import java.util.Scanner;

public class Q2CharCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character: ");
        char ch = sc.next().trim().charAt(0);

        if(ch >= 'a' && ch <= 'z'){
            System.out.println("Lowecase");
        } else {
            System.out.println("Uppercase");
        }
    }
}
