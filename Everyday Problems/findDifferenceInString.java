//https://leetcode.com/problems/find-the-difference/description/
public class findDifferenceInString {
    public static void main(String[] args) {
       String a = "abcd";
       String b = "aebcd";
       System.out.println(findTheDifference(a, b));
    }
    public static char findTheDifference(String s, String t) {
        String str1 = s + t;
        int n = 0;
        for(int i = 0; i < str1.length(); i++){
            n ^= str1.charAt(i);
        }
        return (char)n;
    }
}
