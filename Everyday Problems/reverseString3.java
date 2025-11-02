//https://leetcode.com/problems/reverse-words-in-a-string-iii/description/
public class reverseString3 {
    public static void main(String[] args) {
        String s = "Hello There";
        System.out.println(reverseWords(s));
    }
    public static String reverseWords(String str) {
        String[] str1 = str.split(" ");
        for(int i = 0; i < str1.length; i++){
            str1[i] = new StringBuilder(str1[i]).reverse().toString();
        }
        return String.join(" ", str1);
    }
}
