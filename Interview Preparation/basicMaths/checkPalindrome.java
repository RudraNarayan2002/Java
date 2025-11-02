package basicMaths;
import java.util.Scanner;
public class checkPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check palindrome: ");
        int n = sc.nextInt();
        boolean answer = isPalindrome(n);
        System.out.println("Answer: "+answer);
    }
    public static boolean isPalindrome(int number){
        int duplicate = number;
        int reverseNumber = 0;
        int lastDigit;
        while(number > 0){
            lastDigit = number % 10;
            number /= 10;
            reverseNumber = (reverseNumber * 10) + lastDigit;
        }
        return reverseNumber == duplicate;
    }
}
