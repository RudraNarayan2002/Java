package recursion;

import java.util.Scanner;

public class printNameNTimes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Enter a name that you want to print it " + n + " times:");
        String name = sc.next();
        System.out.println("Output:");
        printNameNTimesFunction(1,n, name);
    }
    public static void printNameNTimesFunction(int i, int n, String name){
        if(i > n) return; //Base case
        System.out.println(name);
        printNameNTimesFunction(i+1, n, name);
    }
}
