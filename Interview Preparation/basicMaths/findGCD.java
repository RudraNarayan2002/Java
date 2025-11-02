package basicMaths;
import java.util.Scanner;
public class findGCD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st number: ");
        int n1 = sc.nextInt();
        System.out.println("Enter 2nd number: ");
        int n2 = sc.nextInt();
        int answer = gcd(n1, n2);
        System.out.println("GCD of the given numbers is: "+answer);
    }
    public static int gcd(int number1, int number2){
        //O(min(number1, number2))
//        int gcdOf2Numbers = 1;
//        for(int i=Math.min(number1, number2); i>=1; i--){
//            if(number1 % i == 0 && number2 % i ==0){
//                return i;
//            }
//        }
//        return gcdOf2Numbers;

        //O(log(phi)min(number1, number2))
        while (number1 > 0 && number2 > 0){
            if(number1 > number2) number1 = number1%number2;
            else number2 = number2%number1;
        }
        if(number1 == 0) return number2;
        return number1;
    }
}
