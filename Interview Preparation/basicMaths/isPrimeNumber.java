package basicMaths;
import java.util.Scanner;
public class isPrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number is prime or not: ");
        int n = sc.nextInt();
        boolean answer = isPrime(n);
        System.out.println(answer);
    }
    public static boolean isPrime(int number){
        //brute force
//        int count = 0;
//        for(int i=1; i<=number; i++){
//            if(number % i == 0){
//                count++;
//            }
//        }
//        if(count == 2){
//            return true;
//        }
//        return false;

        //optimal (sqrt N)
        int count = 0;
        for(int i=1;i<=Math.sqrt(number); i++){
            if(number % i == 0){
                count++;
                if((number/i) != i){
                    count++;
                }
            }
        }
        if(count == 2){
            return true;
        }
        return false;
    }
}
