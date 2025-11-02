package basicMaths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class printAllDivisors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print all divisors of it: ");
        int n = sc.nextInt();
        printAllDivisorsOfNumber(n);
    }
    public static void printAllDivisorsOfNumber(int number){
        //O(N) approach:
//        for (int i = 1; i <= number ; i++) {
//            if(number % i == 0){
//                System.out.print(i+" ");
//            }
//        }

        //O(sqrt(N)) approach:
        ArrayList<Integer> arr = new ArrayList<Integer>();
        //O(sqrt(N))
        for (int i = 1; i <= Math.sqrt(number) ; i++) {
            if(number % i == 0){
//                System.out.print(i+" ");
                arr.add(i);
                if((number/i != i)){
//                    System.out.print((number/i) + " ");
                    arr.add((number/i));
                }
            }
        }
        //O(N log N)
        Collections.sort(arr);
        //O(number of factors)
        for(int j=0; j<arr.size(); j++){
            System.out.print(arr.get(j)+" ");
        }
    }
}
