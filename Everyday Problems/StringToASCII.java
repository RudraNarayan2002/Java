import java.util.Scanner;
public class StringToASCII {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n;
        System.out.println("Enter the number of characters present in an array: ");
        n = in.nextInt();

        System.out.println("Enter the string of "+n+" characters: ");
        String exp = in.next();
        char[] str = exp.toCharArray();

            for (int i = 0; i < str.length; i++) {
                System.out.println(str[i] + "-" +(int)(str[i]) );
            }
    }
}
