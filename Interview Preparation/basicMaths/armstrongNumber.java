package basicMaths;
import java.util.Scanner;
public class armstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check armstrong or not: ");
        int n = sc.nextInt();
        boolean answer = isArmstrongNumber(n);
        System.out.println("Answer: "+answer);
    }
    public static boolean isArmstrongNumber(int number){
        int sum = 0;
        int lastDigit;
        int duplicate = number;
        while (number > 0){
            lastDigit = number % 10;
            sum += (lastDigit*lastDigit*lastDigit);
            number /= 10;
        }
        return sum == duplicate;
    }

}
