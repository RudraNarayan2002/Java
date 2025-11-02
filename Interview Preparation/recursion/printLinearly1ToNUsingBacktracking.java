package recursion;

import java.util.Scanner;

public class printLinearly1ToNUsingBacktracking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        printLinearly1ToNUsingBacktrackingFunction(n, n);
    }
    public static void printLinearly1ToNUsingBacktrackingFunction(int i, int n){
        if(i < 1) return;
        printLinearly1ToNUsingBacktrackingFunction(i-1, n);
        System.out.println(i);
    }
}
