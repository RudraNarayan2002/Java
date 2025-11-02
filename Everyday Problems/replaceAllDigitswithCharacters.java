import java.util.*;
public class replaceAllDigitswithCharacters {
    public static void main(String[] args) {
        String str = "a1c1e1";
        System.out.println(replaceDigits(str));
    }
    public static String replaceDigits(String s) {
        char[] str = s.toCharArray();
        String res = "";
        for(int i=0; i<str.length; i++){
            if(Character.isDigit(str[i])){
                char here = shift(str[i-1], str[i] - '0');
                res += here;
            }else
                res += str[i];
        }
        return res;
    }

    public static char shift(char x, int num){
        char al = (char) (x + num);
        return al;
    }
}
