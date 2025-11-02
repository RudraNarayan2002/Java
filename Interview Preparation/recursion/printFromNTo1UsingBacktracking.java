package recursion;

import java.util.Scanner;

public class printFromNTo1UsingBacktracking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        printFromNTo1UsingBacktrackingFunction(1,n);
    }
    public static void printFromNTo1UsingBacktrackingFunction(int i, int n){
        if(i > n) return;
        printFromNTo1UsingBacktrackingFunction(i+1, n);
        System.out.println(i);
    }

}
