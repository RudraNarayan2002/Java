package recursion;

import java.util.Scanner;

public class sumOfFirstNNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Parametrised Way");
        sumOfFirstNNumbersParametrisedFunction(n,0);       //Parametrised way
        System.out.println("Functional Way");
        System.out.println(sumOfFirstNNumbersFunctionalFunction(n)); //Functional Way
    }

    //Parametrised way
    public static void sumOfFirstNNumbersParametrisedFunction(int i, int sum){

        if(i < 1){
            System.out.println(sum);
            return;
        }
        sumOfFirstNNumbersParametrisedFunction(i - 1, sum+i);
    }

    //Functional Way
    public static int sumOfFirstNNumbersFunctionalFunction(int n){
        if(n == 0) return 0;
        return n + sumOfFirstNNumbersFunctionalFunction(n-1);
    }
}
