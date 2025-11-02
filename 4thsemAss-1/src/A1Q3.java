import java.util.Scanner;

public class A1Q3 {
    public static void main(String[] args) {
        int n, rem = 0, rev = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to find its reverse: ");
        n = sc.nextInt();
        while(n != 0)
        {
            rem = n%10;
            rev = rev*10 + rem;
            n /= 10;
        }
        System.out.println("Reversed Number : " + rev);
    }
}
// Time complexity: O(log(n))