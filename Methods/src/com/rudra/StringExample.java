package com.rudra;

import java.util.Scanner;

public class StringExample {
    public static void main(String[] args) {
//        String message =  greet();
//        System.out.println(message);
        Scanner console = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = console.nextLine();
        String personalised = myGreet(name);
        System.out.println(personalised);
    }
    static String myGreet(String name) {
        String message = "नमस्ते " + name;
        return message;
    }

    static String greet(){
        String greeting = "Booyah!!";
        return  greeting;
    }
}
