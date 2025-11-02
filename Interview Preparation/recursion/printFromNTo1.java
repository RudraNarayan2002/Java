package recursion;

import java.util.Scanner;

public class printFromNTo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        printFromNTo1Function(n,n);
    }
    public static void printFromNTo1Function(int i, int n){
        if(i < 1) return; //Base Case
        System.out.println(i);
        printFromNTo1Function(i-1, n);
    }

}
