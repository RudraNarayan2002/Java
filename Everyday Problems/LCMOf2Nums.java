import java.util.Scanner;
public class LCMOf2Nums {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x, y;
        System.out.println("Enter two numbers to find their LCM: ");
        x = sc.nextInt();
        y = sc.nextInt();
        System.out.println(findLCM(x, y));
    }
    public static int GCD(int x, int y){
        while(y != 0) {
            int temp = x;
            x = y;
            y = temp % y;
        }
        return x;
    }
   public static int findLCM(int x, int y){
        int lcm = (x*y)/GCD(x,y);
        return lcm;
   }
}
