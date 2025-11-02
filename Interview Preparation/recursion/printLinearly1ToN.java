package recursion;

import java.util.Scanner;

public class printLinearly1ToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Output");
        printLinearly1ToNFunction(1, n);
    }
    public static void printLinearly1ToNFunction(int i, int n){
        if(i > n) return; //Base case
        System.out.println(i);
        printLinearly1ToNFunction(i+1, n);
    }
}
