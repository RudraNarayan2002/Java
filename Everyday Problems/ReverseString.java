import java.util.Arrays;
import java.util.Scanner;
public class ReverseString {
    public static void main(String[] args) {
        String str = "Hello World";
        char str5[] = {'H', 'e',  'l', 'l', 'o'};
//        System.out.println(reverseString(str));
        reverseStringChar(str5);
    }
    public static String reverseString(String str){
        int n = str.length();
        char str1[] = str.toCharArray();
        String rev = "";
        for (int i = n-1; i >= 0; i--) {
            rev += str1[i];
        }
        return rev;
    }

    public static void reverseStringChar(char[] s){
       int n = s.length;
       String rev1 = "";
        for (int i = n-1; i >=0 ; i--) {
            rev1 += s[i];
        }
        System.out.println(rev1);
        char str6[] =  rev1.toCharArray();
//        for (int i = 0; i < str6.length; i++) {
//
//        }
        System.out.println(Arrays.toString(str6));

    }
}
