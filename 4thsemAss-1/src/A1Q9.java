import java.util.Scanner;

public class A1Q9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of disks");
        int n=sc.nextInt();
        towerOfHanoi(n, 'A', 'B', 'C');
    }
    public static void towerOfHanoi(int n, char a, char b, char c) {
        if(n>=1) {
            towerOfHanoi(n-1, a, c, b);
            System.out.println("Move "+a+" -> "+b);
            towerOfHanoi(n-1, c, b, a);
        }
    }
}
