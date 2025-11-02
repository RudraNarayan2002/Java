import java.util.*;
public class intToSTringRev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int digit = n;
        int afterDivide = n;
        String exp = "";
        while(afterDivide > 0){
            digit = afterDivide % 10;
            afterDivide = afterDivide / 10;
            if(digit == 0){
                exp += "0";
            } else if (digit == 1) {
                exp += "1";
            }else if (digit == 2) {
                exp += "2";
            }else if (digit == 3) {
                exp += "3";
            }else if (digit == 4) {
                exp += "4";
            }else if (digit == 5) {
                exp += "5";
            }else if (digit == 6) {
                exp += "6";
            }else if (digit == 7) {
                exp += "7";
            }else if (digit == 8) {
                exp += "8";
            }else if (digit == 9) {
                exp += "9";
            }
        }
        System.out.println(exp);
    }
}
