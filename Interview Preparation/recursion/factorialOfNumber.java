package recursion;

import java.util.Scanner;

public class factorialOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Factorial of the number is: ");
        System.out.println(factorialOfNumberFunctionalFunction(n)); //Functional Way
    }
    public static int factorialOfNumberFunctionalFunction(int n){
        if(n == 0) return 1;
        return n * factorialOfNumberFunctionalFunction(n-1);
    }
}
