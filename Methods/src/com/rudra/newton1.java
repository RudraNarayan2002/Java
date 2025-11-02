package com.rudra;
import java.util.Scanner;
public class newton1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        if(str == "Apple" || str == "apple"){
            System.out.println("Gravity");
        } else {
            System.out.println("Space");
        }
    }
}
