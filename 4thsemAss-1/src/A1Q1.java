import java.util.Scanner;

public class A1Q1 {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to predict whether it is prime or not: ");
//        int num = sc.nextInt();
        int num = 3;
        isPrime(num);
    }
    static void isPrime(int n){
        boolean isPrime = true;
        for (int i = 2; i <=Math.sqrt(n) ; i++) {
            if(n%i==0) {
                System.out.println("Number " + n +" is not a prime no");
                isPrime = false;
                break;
            }
        }
        if(isPrime)
            System.out.println("Number " + n +" is a prime no");

        //Time Complexity: O(√N)
    }

}
