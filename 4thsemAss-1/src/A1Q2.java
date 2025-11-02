import java.util.Scanner;

public class A1Q2 {
    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a decimal number");
//        int n=sc.nextInt();
        int n = 3;
        System.out.print("Binary number is : ");
        binary(n);
    }
    static void  binary(int num)
    {
        int i = 0;
        int  bin[]=new int[100];
        bin[0]=0;
        while(num>0)
        {
            bin[i] = num%2;
            i++;
            num = num/2;
        }
        for(int j =i-1;j >= 0;j--)
        {
            System.out.print(bin[j]);
        }
    }
}
