package basicMaths;

import java.util.*;

import static java.lang.Math.log10;

public class countDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to count digits: ");
        int n = sc.nextInt();
        int answer = countDigitsFunction(n);
        System.out.println("Total number of digits in the given number is: "+answer);
    }
    public static int countDigitsFunction(int number){
        //way1
//        int counter = 0;
//
//        while(number>0){
////            int lastdigit = number % 10;
////            System.out.println(lastdigit);
//            counter = counter+ 1;
//            number /= 10;
//        }
//        return counter;

        //way2
        return (int)(log10(number)+1);
    }
}
