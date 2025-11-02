import java.util.Scanner;

public class A1Q10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the numbers to find the gcd");
        int x=sc.nextInt();
        int y=sc.nextInt();
        System.out.println("The GCD of "+x+" & "+y+" is "+GCD(x,y));
    }
    public static int GCD(int m, int n) {
        if (m < n) {
            return (GCD(n, m));
        }
        if (m % n == 0) {
            return (n);
        }
        return (GCD(n, m % n));
    }
}
