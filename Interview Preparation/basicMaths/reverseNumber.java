package basicMaths;

import java.util.Scanner;

public class reverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to reverse it: ");
        int n = sc.nextInt();
        int answer = reverseNumberFunction(n);
        System.out.println("Reversed Number is: "+answer);
    }
    public static int reverseNumberFunction(int number){
        int reverseNumber = 0;
        int lastDigit;
        while(number > 0){
            lastDigit = number % 10;
            number /= 10;
            reverseNumber = (reverseNumber * 10) + lastDigit;
        }
        return reverseNumber;
    }
}
